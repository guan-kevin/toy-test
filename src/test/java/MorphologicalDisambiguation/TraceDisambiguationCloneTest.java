package MorphologicalDisambiguation;

import Corpus.DisambiguatedWord;
import Corpus.DisambiguationCorpus;
import Corpus.Sentence;
import Dictionary.TurkishWordComparator;
import Dictionary.TxtDictionary;
import MorphologicalAnalysis.FsmMorphologicalAnalyzer;
import MorphologicalAnalysis.FsmParse;
import MorphologicalAnalysis.FsmParseList;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Locale;

public class TraceDisambiguationCloneTest {

    @Test
    public void testDisambiguationClone() {
        TxtDictionary dictionary = new TxtDictionary("disambiguation-clone-dictionary.txt",
                new TurkishWordComparator(), "turkish_misspellings.txt");
        DisambiguationCorpus corpus = new DisambiguationCorpus("src/test/resources/disambiguation-clone-corpus.txt");
        runDisambiguation(new LongestRootFirstDisambiguation(), corpus, dictionary);
        runDisambiguation(new DummyDisambiguation(), corpus, dictionary);
        runDisambiguation(new RootFirstDisambiguation(), corpus, dictionary);
        runDisambiguation(new HmmDisambiguation(), corpus, dictionary);
        corpus.numberOfWords();
    }

    private void runDisambiguation(MorphologicalDisambiguator algorithm, DisambiguationCorpus corpus,
                                   TxtDictionary dictionary) {
        FsmMorphologicalAnalyzer fsm = new FsmMorphologicalAnalyzer(dictionary);
        algorithm.train(corpus);
        for (int i = 0; i < corpus.sentenceCount(); i++) {
            Sentence sentence = corpus.getSentence(i);
            FsmParseList[] analyses = fsm.robustMorphologicalAnalysis(sentence);
            ArrayList<FsmParse> parses = algorithm.disambiguate(analyses);
            for (int j = 0; j < sentence.wordCount(); j++) {
                DisambiguatedWord word = (DisambiguatedWord) sentence.getWord(j);
                if (!parses.get(j).transitionList().toLowerCase(new Locale("tr"))
                        .equals(word.getParse().toString().toLowerCase(new Locale("tr")))) {
                    parses.get(j).getWord().equals(word.getParse().getWord());
                }
            }
        }
    }
}
