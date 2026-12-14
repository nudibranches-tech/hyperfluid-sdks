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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The Assistant's part of a describe Change, as the page shows it at work.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AssistantState {
    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("files")
    private List<String> files;

    @JsonProperty("proposals")
    private Integer proposals;

    @JsonProperty("refused")
    private List<String> refused;

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("state")
    private AssistantStateKind state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AssistantState() {}

    private AssistantState(Builder builder) {
        this.error = builder.error;
        this.files = Utils.copyList(builder.files);
        this.proposals = builder.proposals;
        this.refused = Utils.copyList(builder.refused);
        this.since = builder.since;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AssistantState}.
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
        builder.error = error;
        builder.files = Utils.mutableList(files);
        builder.proposals = proposals;
        builder.refused = Utils.mutableList(refused);
        builder.since = since;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The files it reads, from the repository root.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> files() {
        return Optional.ofNullable(files);
    }

    /**
     * What it proposed so far.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> proposals() {
        return Optional.ofNullable(proposals);
    }

    /**
     * Lines it wrote that are no proposal, each with why.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> refused() {
        return Optional.ofNullable(refused);
    }

    /**
     * The {@code since} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public AssistantStateKind state() {
        return Utils.required(state, "state");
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
        AssistantState that = (AssistantState) o;
        return Objects.equals(error, that.error)
                && Objects.equals(files, that.files)
                && Objects.equals(proposals, that.proposals)
                && Objects.equals(refused, that.refused)
                && Objects.equals(since, that.since)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(error, files, proposals, refused, since, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "AssistantState{"
                + "error="
                + error
                + ", files="
                + files
                + ", proposals="
                + proposals
                + ", refused="
                + refused
                + ", since="
                + since
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AssistantState}. */
    public static final class Builder {
        private JsonField<String> error = JsonField.missing();
        private List<String> files;
        private Integer proposals;
        private List<String> refused;
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private AssistantStateKind state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The files it reads, from the repository root.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<String> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(String item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
            return this;
        }

        /**
         * What it proposed so far.
         *
         * @param proposals the value
         * @return this builder
         */
        public Builder proposals(Integer proposals) {
            this.proposals = proposals;
            return this;
        }

        /**
         * Lines it wrote that are no proposal, each with why.
         *
         * @param refused the value
         * @return this builder
         */
        public Builder refused(List<String> refused) {
            this.refused = Utils.mutableList(refused);
            return this;
        }

        /**
         * Adds an item to {@code refused}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRefusedItem(String item) {
            if (this.refused == null) {
                this.refused = new ArrayList<>();
            }
            this.refused.add(item);
            return this;
        }

        /**
         * The {@code since} property.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(AssistantStateKind state) {
            this.state = state;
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
         * The {@code AssistantState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AssistantState build() {
            Utils.checkRequired(state, "state");
            return new AssistantState(this);
        }
    }

    /**
     * Parse {@code json} as {@code AssistantState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AssistantState fromJson(String json) {
        return Utils.parse(json, AssistantState.class);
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
