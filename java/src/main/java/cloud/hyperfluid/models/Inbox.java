// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What <code>GET inbox</code> returns.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Inbox {
    @JsonProperty("items")
    private List<InboxItem> items;

    @JsonProperty("next")
    private List<InboxItem> next;

    @JsonProperty("unread")
    private List<InboxUnread> unread;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Inbox() {}

    private Inbox(Builder builder) {
        this.items = Utils.copyList(builder.items);
        this.next = Utils.copyList(builder.next);
        this.unread = Utils.copyList(builder.unread);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Inbox}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.items = Utils.mutableList(items);
        builder.next = Utils.mutableList(next);
        builder.unread = Utils.mutableList(unread);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What waits on the caller, the oldest first.
     *
     * @return the value, never null
     */
    public List<InboxItem> items() {
        return Utils.required(items, "items");
    }

    /**
     * The first step of each product that waits on a person, the caller or not: the catalog's
     * "Next" column. A product with none is absent.
     *
     * @return the value, never null
     */
    public List<InboxItem> next() {
        return Utils.required(next, "next");
    }

    /**
     * Changes, or whole products, whose state could not be read.
     *
     * @return the value, never null
     */
    public List<InboxUnread> unread() {
        return Utils.required(unread, "unread");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Inbox that = (Inbox) o;
        return Objects.equals(items, that.items)
                && Objects.equals(next, that.next)
                && Objects.equals(unread, that.unread)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, next, unread, additionalProperties);
    }

    @Override
    public String toString() {
        return "Inbox{"
                + "items="
                + items
                + ", next="
                + next
                + ", unread="
                + unread
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Inbox}. */
    public static final class Builder {
        private List<InboxItem> items;
        private List<InboxItem> next;
        private List<InboxUnread> unread;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What waits on the caller, the oldest first.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<InboxItem> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(InboxItem item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The first step of each product that waits on a person, the caller or not: the catalog's
         * "Next" column. A product with none is absent.
         *
         * @param next the value
         * @return this builder
         */
        public Builder next(List<InboxItem> next) {
            this.next = Utils.mutableList(next);
            return this;
        }

        /**
         * Adds an item to {@code next}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNextItem(InboxItem item) {
            if (this.next == null) {
                this.next = new ArrayList<>();
            }
            this.next.add(item);
            return this;
        }

        /**
         * Changes, or whole products, whose state could not be read.
         *
         * @param unread the value
         * @return this builder
         */
        public Builder unread(List<InboxUnread> unread) {
            this.unread = Utils.mutableList(unread);
            return this;
        }

        /**
         * Adds an item to {@code unread}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUnreadItem(InboxUnread item) {
            if (this.unread == null) {
                this.unread = new ArrayList<>();
            }
            this.unread.add(item);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code Inbox}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Inbox build() {
            Utils.checkRequired(items, "items");
            Utils.checkRequired(next, "next");
            Utils.checkRequired(unread, "unread");
            return new Inbox(this);
        }
    }

    /**
     * Parse {@code json} as {@code Inbox}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Inbox fromJson(String json) {
        return Utils.parse(json, Inbox.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
