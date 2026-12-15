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
import java.util.Optional;

/**
 * "Keep" proposals (as proposed, or with the person's words), or "Keep all from files".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KeepDescribeRequest {
    @JsonProperty("edits")
    private List<EditedProposal> edits;

    @JsonProperty("from_files")
    private Boolean fromFiles;

    @JsonProperty("ids")
    private List<String> ids;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KeepDescribeRequest() {}

    private KeepDescribeRequest(Builder builder) {
        this.edits = Utils.copyList(builder.edits);
        this.fromFiles = builder.fromFiles;
        this.ids = Utils.copyList(builder.ids);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KeepDescribeRequest}.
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
        builder.edits = Utils.mutableList(edits);
        builder.fromFiles = fromFiles;
        builder.ids = Utils.mutableList(ids);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Proposals kept with the person's words: the item's body, the Part, or <code>{content}</code>
     * of an Interface file.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EditedProposal>> edits() {
        return Optional.ofNullable(edits);
    }

    /**
     * Every proposal read from files and still proposed.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> fromFiles() {
        return Optional.ofNullable(fromFiles);
    }

    /**
     * The {@code ids} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> ids() {
        return Optional.ofNullable(ids);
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
        KeepDescribeRequest that = (KeepDescribeRequest) o;
        return Objects.equals(edits, that.edits)
                && Objects.equals(fromFiles, that.fromFiles)
                && Objects.equals(ids, that.ids)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(edits, fromFiles, ids, additionalProperties);
    }

    @Override
    public String toString() {
        return "KeepDescribeRequest{"
                + "edits="
                + edits
                + ", fromFiles="
                + fromFiles
                + ", ids="
                + ids
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KeepDescribeRequest}. */
    public static final class Builder {
        private List<EditedProposal> edits;
        private Boolean fromFiles;
        private List<String> ids;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Proposals kept with the person's words: the item's body, the Part, or <code>{content}
         * </code> of an Interface file.
         *
         * @param edits the value
         * @return this builder
         */
        public Builder edits(List<EditedProposal> edits) {
            this.edits = Utils.mutableList(edits);
            return this;
        }

        /**
         * Adds an item to {@code edits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEditsItem(EditedProposal item) {
            if (this.edits == null) {
                this.edits = new ArrayList<>();
            }
            this.edits.add(item);
            return this;
        }

        /**
         * Every proposal read from files and still proposed.
         *
         * @param fromFiles the value
         * @return this builder
         */
        public Builder fromFiles(Boolean fromFiles) {
            this.fromFiles = fromFiles;
            return this;
        }

        /**
         * The {@code ids} property.
         *
         * @param ids the value
         * @return this builder
         */
        public Builder ids(List<String> ids) {
            this.ids = Utils.mutableList(ids);
            return this;
        }

        /**
         * Adds an item to {@code ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIdsItem(String item) {
            if (this.ids == null) {
                this.ids = new ArrayList<>();
            }
            this.ids.add(item);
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
         * The {@code KeepDescribeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KeepDescribeRequest build() {
            return new KeepDescribeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code KeepDescribeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KeepDescribeRequest fromJson(String json) {
        return Utils.parse(json, KeepDescribeRequest.class);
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
