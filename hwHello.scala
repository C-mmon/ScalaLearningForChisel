class Hello extends Module
{
  val io= IO(new Bundle 
             {
               val out = Output(UInt(8.W))
             })


  //Declare a 8-bit register named reg with a reset value of 0
  val reg= RegInit(0.U(8.W))
  //On every rising clock edge, the register takes the value reg+1
  reg := reg +1.U
  //Output is driven by the current register value
  //this connect the hardware wire io.out to the current value of reg.
  io.out := reg
  //There is no concept of reading from an output in hw descriptor.
  // YOu always describe hhow signals are driven
  
}
