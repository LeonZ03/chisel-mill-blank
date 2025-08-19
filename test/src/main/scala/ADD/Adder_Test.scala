package ADD



import chisel3._
import chisel3.experimental.BundleLiterals._
import chisel3.simulator.EphemeralSimulator._
import org.scalatest.freespec.AnyFreeSpec
import org.scalatest.matchers.must.Matchers
import scala.util.Random




class Adder_Test extends AnyFreeSpec with Matchers {

  "Adder should PASS" in {
    simulate(new Adder) { dut =>
        dut.io.a.poke("h1".U)
        dut.io.b.poke("h2".U)
        dut.clock.step(1)

        //打印输出
        println(s"out: ${dut.io.out.peek().litValue}")

    }

  }

}