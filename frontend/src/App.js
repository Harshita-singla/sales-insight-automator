import {useState} from "react"
import axios from "axios"

function App(){

const [file,setFile]=useState(null)
const [email,setEmail]=useState("")
const [msg,setMsg]=useState("")

const submit = async ()=>{

const formData = new FormData()

formData.append("file",file)
formData.append("email",email)

const res = await axios.post(
"http://localhost:8080/api/analyze",
formData
)

setMsg("Email Sent Successfully")

}

return(

<div style={{padding:"40px"}}>

<h2>Sales Insight Automator</h2>

<input
type="file"
onChange={(e)=>setFile(e.target.files[0])}
/>

<br/><br/>

<input
placeholder="Recipient Email"
onChange={(e)=>setEmail(e.target.value)}
/>

<br/><br/>

<button onClick={submit}>
Generate Summary
</button>

<p>{msg}</p>

</div>

)

}

export default App