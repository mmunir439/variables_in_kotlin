//varible container
//Mutable and immutable variables
//With var, we can assign a value, then change the value later in the program. 
//With val, we can assign a value once.
//If we try to change it to something else, we get an error.
//inference: compiler automatically dtects the type on compile time on the based of value
fun variable(){
    var x: Int=4; // so x is the mutable variable here.
    val y: Int=7;// immuable variable
//    println(y=y+x); it is error because of immutability.
    x=x+2;
    println(x);
}
fun main(){
    variable()
}