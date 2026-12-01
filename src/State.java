
// JS: good idea to use an enum for this.
// However, it belongs in the Node class, as a public enum.  
// Classes can define their own enums, and this one has no meaning apart
// from the Node class.   You would then refer to it as Node.State.Start, etc.
// when referring to it outside the class. 

public enum State {
    Start,
    End,
    Neither,
}
