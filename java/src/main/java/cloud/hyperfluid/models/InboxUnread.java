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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A Change whose next action could not be read, or a product whose Changes and releases could not
 * be: listed, never silently left out.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboxUnread {
    @JsonProperty("change")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InboxChange> change = JsonField.missing();

    @JsonProperty("product_id")
    private UUID productId;

    @JsonProperty("product_name")
    private String productName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboxUnread() {}

    private InboxUnread(Builder builder) {
        this.change = builder.change;
        this.productId = builder.productId;
        this.productName = builder.productName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboxUnread}.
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
        builder.change = change;
        builder.productId = productId;
        builder.productName = productName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InboxChange> change() {
        return change.asOptional();
    }

    /**
     * The {@code product_id} property.
     *
     * @return the value, never null
     */
    public UUID productId() {
        return Utils.required(productId, "product_id");
    }

    /**
     * The {@code product_name} property.
     *
     * @return the value, never null
     */
    public String productName() {
        return Utils.required(productName, "product_name");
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
        InboxUnread that = (InboxUnread) o;
        return Objects.equals(change, that.change)
                && Objects.equals(productId, that.productId)
                && Objects.equals(productName, that.productName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(change, productId, productName, additionalProperties);
    }

    @Override
    public String toString() {
        return "InboxUnread{"
                + "change="
                + change
                + ", productId="
                + productId
                + ", productName="
                + productName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboxUnread}. */
    public static final class Builder {
        private JsonField<InboxChange> change = JsonField.missing();
        private UUID productId;
        private String productName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change} property.
         *
         * @param change the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder change(InboxChange change) {
            this.change = JsonField.ofNullable(change);
            return this;
        }

        /**
         * The {@code product_id} property.
         *
         * @param productId the value
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = productId;
            return this;
        }

        /**
         * The {@code product_name} property.
         *
         * @param productName the value
         * @return this builder
         */
        public Builder productName(String productName) {
            this.productName = productName;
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
         * The {@code InboxUnread}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboxUnread build() {
            Utils.checkRequired(productId, "product_id");
            Utils.checkRequired(productName, "product_name");
            return new InboxUnread(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboxUnread}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboxUnread fromJson(String json) {
        return Utils.parse(json, InboxUnread.class);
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
