// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * Where one item of the Spec comes from: every version that changed it up to the version read,
 * oldest first, and the first release that ran it as it reads there in Production.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ItemOrigin {
    @JsonProperty("history")
    private List<ItemStep> history;

    @JsonProperty("key")
    private String key;

    @JsonProperty("live_since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> liveSince = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ItemOrigin() {}

    private ItemOrigin(Builder builder) {
        this.history = Utils.copyList(builder.history);
        this.key = builder.key;
        this.liveSince = builder.liveSince;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ItemOrigin}.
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
        builder.history = Utils.mutableList(history);
        builder.key = key;
        builder.liveSince = liveSince;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code history} property.
     *
     * @return the value, never null
     */
    public List<ItemStep> history() {
        return Utils.required(history, "history");
    }

    /**
     * <code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>, as the items of the Spec are keyed.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code live_since} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> liveSince() {
        return liveSince.asOptional();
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
        ItemOrigin that = (ItemOrigin) o;
        return Objects.equals(history, that.history)
                && Objects.equals(key, that.key)
                && Objects.equals(liveSince, that.liveSince)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(history, key, liveSince, additionalProperties);
    }

    @Override
    public String toString() {
        return "ItemOrigin{"
                + "history="
                + history
                + ", key="
                + key
                + ", liveSince="
                + liveSince
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ItemOrigin}. */
    public static final class Builder {
        private List<ItemStep> history;
        private String key;
        private JsonField<ReleaseRef> liveSince = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code history} property.
         *
         * @param history the value
         * @return this builder
         */
        public Builder history(List<ItemStep> history) {
            this.history = Utils.mutableList(history);
            return this;
        }

        /**
         * Adds an item to {@code history}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHistoryItem(ItemStep item) {
            if (this.history == null) {
                this.history = new ArrayList<>();
            }
            this.history.add(item);
            return this;
        }

        /**
         * <code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>, as the items of the Spec are keyed.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code live_since} property.
         *
         * @param liveSince the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder liveSince(ReleaseRef liveSince) {
            this.liveSince = JsonField.ofNullable(liveSince);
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
         * The {@code ItemOrigin}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ItemOrigin build() {
            Utils.checkRequired(history, "history");
            Utils.checkRequired(key, "key");
            return new ItemOrigin(this);
        }
    }

    /**
     * Parse {@code json} as {@code ItemOrigin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ItemOrigin fromJson(String json) {
        return Utils.parse(json, ItemOrigin.class);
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
