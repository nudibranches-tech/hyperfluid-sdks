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
 * "Drop": some proposed edits, or the whole proposal with its instruction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DropProposalRequest {
    @JsonProperty("ids")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> ids = JsonField.missing();

    @JsonProperty("keys")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> keys = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DropProposalRequest() {}

    private DropProposalRequest(Builder builder) {
        this.ids = builder.ids.map(Utils::copyList);
        this.keys = builder.keys.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DropProposalRequest}.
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
        builder.ids = ids.map(Utils::mutableList);
        builder.keys = keys.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The edits to drop; the whole proposal when absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> ids() {
        return ids.asOptional();
    }

    /**
     * The items to drop, by the key their delta names; added to <code>ids</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> keys() {
        return keys.asOptional();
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
        DropProposalRequest that = (DropProposalRequest) o;
        return Objects.equals(ids, that.ids)
                && Objects.equals(keys, that.keys)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ids, keys, additionalProperties);
    }

    @Override
    public String toString() {
        return "DropProposalRequest{"
                + "ids="
                + ids
                + ", keys="
                + keys
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DropProposalRequest}. */
    public static final class Builder {
        private JsonField<List<String>> ids = JsonField.missing();
        private JsonField<List<String>> keys = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The edits to drop; the whole proposal when absent.
         *
         * @param ids the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ids(List<String> ids) {
            this.ids = JsonField.ofNullable(Utils.mutableList(ids));
            return this;
        }

        /**
         * Adds an item to {@code ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIdsItem(String item) {
            List<String> items = this.ids.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.ids = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The items to drop, by the key their delta names; added to <code>ids</code>.
         *
         * @param keys the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = JsonField.ofNullable(Utils.mutableList(keys));
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            List<String> items = this.keys.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.keys = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code DropProposalRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DropProposalRequest build() {
            return new DropProposalRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DropProposalRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DropProposalRequest fromJson(String json) {
        return Utils.parse(json, DropProposalRequest.class);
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
