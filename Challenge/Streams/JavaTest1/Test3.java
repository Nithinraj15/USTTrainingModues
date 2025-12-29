abstract class Instrument {
	protected String name;

	public Instrument(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public abstract String play();
}

abstract class StringInstrument extends Instrument {
	public StringInstrument(String name) {
		super(name);
	}
	public abstract String tune();
}

abstract class WindInstrument extends Instrument {
	public WindInstrument(String name) {
		super(name);
	}
	public abstract String blow();
}

class Guitar extends StringInstrument {
	public Guitar(String name) {
		super(name);
	}

	// Your code here: Implement play() and tune()
	@Override
	public String play() {
		return "Strumming strings...";
	}

	@Override
	public String tune() {
		return "Tuning strings...";
	}
}

class Flute extends WindInstrument {
	public Flute(String name) {
		super(name);
	}

	// Your code here: Implement play() and blow()
	@Override
	public String play() {
		return "Producing melodious sounds...";
	}

	@Override
	public String blow() {
		return "Blowing into mouthpiece...";
	}
}