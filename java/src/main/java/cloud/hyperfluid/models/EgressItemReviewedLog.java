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
 * A reviewer of the organization accepted, refused or escalated an item, or the cockpit accepted or
 * refused an escalated one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressItemReviewedLog {
    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("decision")
    private EgressReviewDecision decision;

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("item_key")
    private String itemKey;

    @JsonProperty("list")
    private String list;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressItemReviewedLog() {}

    private EgressItemReviewedLog(Builder builder) {
        this.comment = builder.comment;
        this.decision = builder.decision;
        this.destination = builder.destination;
        this.harborId = builder.harborId;
        this.itemKey = builder.itemKey;
        this.list = builder.list;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressItemReviewedLog}.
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
        builder.comment = comment;
        builder.decision = decision;
        builder.destination = destination;
        builder.harborId = harborId;
        builder.itemKey = itemKey;
        builder.list = list;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> comment() {
        return comment.asOptional();
    }

    /**
     * The {@code decision} property.
     *
     * @return the value, never null
     */
    public EgressReviewDecision decision() {
        return Utils.required(decision, "decision");
    }

    /**
     * Display form of the item (<code>example.com:443/TCP</code>).
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code item_key} property.
     *
     * @return the value, never null
     */
    public String itemKey() {
        return Utils.required(itemKey, "item_key");
    }

    /**
     * The {@code list} property.
     *
     * @return the value, never null
     */
    public String list() {
        return Utils.required(list, "list");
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
        EgressItemReviewedLog that = (EgressItemReviewedLog) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(decision, that.decision)
                && Objects.equals(destination, that.destination)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(itemKey, that.itemKey)
                && Objects.equals(list, that.list)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comment, decision, destination, harborId, itemKey, list, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressItemReviewedLog{"
                + "comment="
                + comment
                + ", decision="
                + decision
                + ", destination="
                + destination
                + ", harborId="
                + harborId
                + ", itemKey="
                + itemKey
                + ", list="
                + list
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressItemReviewedLog}. */
    public static final class Builder {
        private JsonField<String> comment = JsonField.missing();
        private EgressReviewDecision decision;
        private String destination;
        private UUID harborId;
        private String itemKey;
        private String list;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comment} property.
         *
         * @param comment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = JsonField.ofNullable(comment);
            return this;
        }

        /**
         * The {@code decision} property.
         *
         * @param decision the value
         * @return this builder
         */
        public Builder decision(EgressReviewDecision decision) {
            this.decision = decision;
            return this;
        }

        /**
         * Display form of the item (<code>example.com:443/TCP</code>).
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code item_key} property.
         *
         * @param itemKey the value
         * @return this builder
         */
        public Builder itemKey(String itemKey) {
            this.itemKey = itemKey;
            return this;
        }

        /**
         * The {@code list} property.
         *
         * @param list the value
         * @return this builder
         */
        public Builder list(String list) {
            this.list = list;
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
         * The {@code EgressItemReviewedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressItemReviewedLog build() {
            Utils.checkRequired(decision, "decision");
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(itemKey, "item_key");
            Utils.checkRequired(list, "list");
            return new EgressItemReviewedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressItemReviewedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressItemReviewedLog fromJson(String json) {
        return Utils.parse(json, EgressItemReviewedLog.class);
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
