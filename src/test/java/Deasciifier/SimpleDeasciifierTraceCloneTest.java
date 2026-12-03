package Deasciifier;

import Corpus.Sentence;
import Dictionary.TurkishWordComparator;
import Dictionary.TxtDictionary;
import MorphologicalAnalysis.FsmMorphologicalAnalyzer;
import org.junit.Before;
import org.junit.Test;

public class SimpleDeasciifierTraceCloneTest {

    private FsmMorphologicalAnalyzer fsm;

    @Before
    public void setUp() {
        fsm = new FsmMorphologicalAnalyzer(new TxtDictionary(
                "deasciifier-clone-dictionary.txt", new TurkishWordComparator(), "turkish_misspellings.txt"));
    }

    @Test
    public void testDeasciify2Clone() {
        SimpleDeasciifier simpleDeasciifier = new SimpleDeasciifier(fsm);
        simpleDeasciifier.deasciify(new Sentence("hakkinda")).toString();
        simpleDeasciifier.deasciify(new Sentence("kucuk")).toString();
        simpleDeasciifier.deasciify(new Sentence("karsilikli")).toString();
    }
}
