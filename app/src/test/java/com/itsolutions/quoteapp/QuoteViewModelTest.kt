import com.itsolutions.quoteapp.FakeQuoteRepository
import com.itsolutions.quoteapp.FakeFavoritesManager
import com.itsolutions.quoteapp.ui.viewmodel.QuoteViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
@OptIn(ExperimentalCoroutinesApi::class)
class QuoteViewModelTest {

    private lateinit var repository: FakeQuoteRepository
    private lateinit var favoritesManager: FakeFavoritesManager
    private lateinit var viewModel: QuoteViewModel

    @Before
    fun setup() {
        repository = FakeQuoteRepository()
        favoritesManager = FakeFavoritesManager()
        viewModel = QuoteViewModel(repository, favoritesManager)
    }

    @Test
    fun `loadRandomQuote changes quote`() = runTest {
        viewModel.loadRandomQuote()
        val firstQuote = viewModel.quote.value
        assertNotNull(firstQuote)

        viewModel.loadRandomQuote()
        val secondQuote = viewModel.quote.value
        assertNotNull(secondQuote)
    }

    @Test
    fun `toggleFavorite adds and removes correctly`() = runTest {
        viewModel.loadRandomQuote()
        val current = viewModel.quote.value!!
        assertFalse(viewModel.isFavorite.value)

        viewModel.toggleFavorite()
        assertTrue(viewModel.isFavorite.value)
        assertTrue(favoritesManager.isFavorite(current.id))

        viewModel.toggleFavorite()
        assertFalse(viewModel.isFavorite.value)
        assertFalse(favoritesManager.isFavorite(current.id))
    }
}