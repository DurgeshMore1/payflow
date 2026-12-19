import { useState } from 'react'
import {PaymentList} from './PaymentList.jsx'

export default function App() {

  return (
      <main style={{fontFamily: 'system-ui, sans-serif', padding: 24}}>
        <h1>PayFlow payments</h1>
        <PaymentList/>
      </main>
  )
}

