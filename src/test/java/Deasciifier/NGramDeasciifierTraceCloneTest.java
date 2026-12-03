package Deasciifier;

import Corpus.Sentence;
import Dictionary.TurkishWordComparator;
import Dictionary.TxtDictionary;
import MorphologicalAnalysis.FsmMorphologicalAnalyzer;
import Ngram.LaplaceSmoothing;
import Ngram.NGram;
import Ngram.NoSmoothing;
import org.junit.Before;
import org.junit.Test;

public class NGramDeasciifierTraceCloneTest {

    private FsmMorphologicalAnalyzer fsm;
    private NGram<String> nGram;

    @Before
    public void setUp() {
        fsm = new FsmMorphologicalAnalyzer(new TxtDictionary(
                "ngram-clone-dictionary.txt", new TurkishWordComparator(), "turkish_misspellings.txt"));
        nGram = new NGram<String>("ngram.txt");
        nGram.calculateNGramProbabilities(new NoSmoothing<>());
    }

    @Test
    public void testDeasciify2Clone() {
        NGramDeasciifier nGramDeasciifier = new NGramDeasciifier(fsm, nGram, false);
        nGramDeasciifier.deasciify(new Sentence("noter hakkinda")).toString();
        nGramDeasciifier.deasciify(new Sentence("sandik medrese")).toString();
        nGramDeasciifier.deasciify(new Sentence("kuran'ı karsilikli")).toString();
    }

    @Test
    public void testDeasciify3Clone() {
        nGram.calculateNGramProbabilities(new LaplaceSmoothing<>());
        NGramDeasciifier nGramDeasciifier = new NGramDeasciifier(fsm, nGram, true);
        nGramDeasciifier.deasciify(new Sentence("dün aksam yenı aldıgımız cam ağacını susledık")).toString();
        nGramDeasciifier.deasciify(new Sentence("unlu sanatçı tartismali konu hakkinda demec vermekten kacindi")).toString();
        nGramDeasciifier.deasciify(new Sentence("koylu de durumdan oldukca şikayetciydi")).toString();
    }
}
