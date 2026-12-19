import  {useEffect, useState} from 'react'

const STATUS_STYLES = {
    CREATED:    { label: 'Created',    color: '#475467', background: '#F2F4F7' },
    PROCESSING: { label: 'Processing', color: '#175CD3', background: '#EFF8FF' },
    PENDING:    { label: 'Pending',    color: '#B54708', background: '#FFFAEB' },
    SUCCEEDED:  { label: 'Succeeded',  color: '#067647', background: '#ECFDF3' },
    FAILED:     { label: 'Failed',     color: '#B42318', background: '#FEF3F2' },
    REFUNDED:   { label: 'Refunded',   color: '#5925DC', background: '#F4F3FF' },
}


function formateRupees(paise){
    return '₹' + (paise/100).toLocaleString('en-IN', {minimumFractionDigits:2, maximumFractionDigits:2})
}

function StatusBadge({ status }) {
    const style = STATUS_STYLES[status] ?? STATUS_STYLES.CREATED
    return (
        <span style={{
            color: style.color,
            background: style.background,
            padding: '2px 10px',
            borderRadius: 999,
            fontSize: 13,
            fontWeight: 500,
        }}>
      {style.label}
    </span>
    )
}

export function PaymentList(){

    const [payments, setPayments] = useState([]);
    const [error, setError]  = useState();

    async function load(){
        try {
            const response = await fetch('api/payments')
            if (!response.ok) throw new Error('Request failed')
            setPayments(await response.json())
            setError(null)
        }catch {
            setError("Cannot reach the backend, Is spring boot running?")
        }
    }

    useEffect(()=>{
        load()
        const timmer = setInterval(load, 3000)
        return ()=> clearInterval(timmer)
    }, [])

    if (error) return <p style={{ color: '#B42318' }}>{error}</p>
    if (payments.length === 0) return <p>No payments yet. Create one in Postman.</p>

    return (
        <>
        <h1>Payment table</h1>
        <table style={{ borderCollapse: 'collapse', width: '100%', maxWidth: 720,  margin: '0 auto' }}>
            <thead>
            <tr style={{ textAlign: 'left', borderBottom: '2px solid #D0D5DD' }}>
                <th style={{ padding: 8 }}>ID</th>
                <th style={{ padding: 8 }}>Amount</th>
                <th style={{ padding: 8 }}>Status</th>
                <th style={{ padding: 8 }}>Last updated</th>
            </tr>
            </thead>
            <tbody>
            {payments.map((p) => (
                <tr key={p.id} style={{ borderBottom: '1px solid #EAECF0' }}>
                    <td style={{ padding: 8 }}>{p.id}</td>
                    <td style={{ padding: 8 }}>{formateRupees(p.amountInPaise)}</td>
                    <td style={{ padding: 8 }}><StatusBadge status={p.status} /></td>
                    <td style={{ padding: 8 }}>{new Date(p.updatedAt).toLocaleString('en-IN')}</td>
                </tr>
            ))}
            </tbody>
        </table>
        </>
    )

}

