// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.Page;
import cloud.hyperfluid.models.BifrostEventDto;
import cloud.hyperfluid.models.BifrostEventsResponse;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * A page of {@link MonitoringBifrost#listEvents}: the {@link BifrostEventDto} items of one
 * response, and the properties of its body, {@link BifrostEventsResponse}.
 *
 * <p>Iterating it yields every item from this page on, fetching the next pages as the iteration
 * goes.
 */
public final class MonitoringBifrostListEventsPage
        extends Page<MonitoringBifrostListEventsPage, BifrostEventDto> {
    private final BifrostEventsResponse body;

    /**
     * A page, built by the SDK.
     *
     * @param body the response body
     * @param items the items of the page
     * @param next fetches the next page, or null on the last page
     */
    public MonitoringBifrostListEventsPage(
            BifrostEventsResponse body,
            List<BifrostEventDto> items,
            Supplier<MonitoringBifrostListEventsPage> next) {
        super(items, next);
        this.body = body;
    }

    /**
     * The response body, as received.
     *
     * @return the body
     */
    public BifrostEventsResponse body() {
        return body;
    }

    /**
     * The {@code end} property.
     *
     * @return the value, never null
     */
    public Long end() {
        return body.end();
    }

    /**
     * The {@code events} property.
     *
     * @return the value, never null
     */
    public List<BifrostEventDto> events() {
        return body.events();
    }

    /**
     * Opaque cursor for the next page; <code>None</code> when this was the last page.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> nextCursor() {
        return body.nextCursor();
    }

    /**
     * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, never null
     */
    public String range() {
        return body.range();
    }

    /**
     * The {@code start} property.
     *
     * @return the value, never null
     */
    public Long start() {
        return body.start();
    }

    @Override
    public String toString() {
        return "MonitoringBifrostListEventsPage{body="
                + body
                + ", hasNextPage="
                + hasNextPage()
                + "}";
    }
}
