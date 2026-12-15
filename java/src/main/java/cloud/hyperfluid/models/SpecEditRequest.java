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
import java.util.UUID;

/**
 * Edits of the Spec, into a draft.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpecEditRequest {
    @JsonProperty("change_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> changeId = JsonField.missing();

    @JsonProperty("edits")
    private List<ItemEdit> edits;

    @JsonProperty("new_change")
    private Boolean newChange;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpecEditRequest() {}

    private SpecEditRequest(Builder builder) {
        this.changeId = builder.changeId;
        this.edits = Utils.copyList(builder.edits);
        this.newChange = builder.newChange;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpecEditRequest}.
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
        builder.changeId = changeId;
        builder.edits = Utils.mutableList(edits);
        builder.newChange = newChange;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the
     * first edit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> changeId() {
        return changeId.asOptional();
    }

    /**
     * The {@code edits} property.
     *
     * @return the value, never null
     */
    public List<ItemEdit> edits() {
        return Utils.required(edits, "edits");
    }

    /**
     * Start a new draft for these edits ("New change").
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> newChange() {
        return Optional.ofNullable(newChange);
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
        SpecEditRequest that = (SpecEditRequest) o;
        return Objects.equals(changeId, that.changeId)
                && Objects.equals(edits, that.edits)
                && Objects.equals(newChange, that.newChange)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changeId, edits, newChange, additionalProperties);
    }

    @Override
    public String toString() {
        return "SpecEditRequest{"
                + "changeId="
                + changeId
                + ", edits="
                + edits
                + ", newChange="
                + newChange
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpecEditRequest}. */
    public static final class Builder {
        private JsonField<UUID> changeId = JsonField.missing();
        private List<ItemEdit> edits;
        private Boolean newChange;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by
         * the first edit.
         *
         * @param changeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = JsonField.ofNullable(changeId);
            return this;
        }

        /**
         * The {@code edits} property.
         *
         * @param edits the value
         * @return this builder
         */
        public Builder edits(List<ItemEdit> edits) {
            this.edits = Utils.mutableList(edits);
            return this;
        }

        /**
         * Adds an item to {@code edits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEditsItem(ItemEdit item) {
            if (this.edits == null) {
                this.edits = new ArrayList<>();
            }
            this.edits.add(item);
            return this;
        }

        /**
         * Start a new draft for these edits ("New change").
         *
         * @param newChange the value
         * @return this builder
         */
        public Builder newChange(Boolean newChange) {
            this.newChange = newChange;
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
         * The {@code SpecEditRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpecEditRequest build() {
            Utils.checkRequired(edits, "edits");
            return new SpecEditRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpecEditRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SpecEditRequest fromJson(String json) {
        return Utils.parse(json, SpecEditRequest.class);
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
