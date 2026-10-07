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

/**
 * Result of adding a repository to a workstation.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AddWorkstationRepositoryResponse {
    @JsonProperty("cloned")
    private Boolean cloned;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("repository")
    private WorkstationRepositoryResponse repository;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AddWorkstationRepositoryResponse() {}

    private AddWorkstationRepositoryResponse(Builder builder) {
        this.cloned = builder.cloned;
        this.message = builder.message;
        this.repository = builder.repository;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AddWorkstationRepositoryResponse}.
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
        builder.cloned = cloned;
        builder.message = message;
        builder.repository = repository;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the repository was cloned into the running pod straight away. <code>false</code>
     * means the workstation was not running (or the clone failed, e.g. egress down) — the declared
     * state is saved either way and the entrypoint clones it on the pod's next start.
     *
     * @return the value, never null
     */
    public Boolean cloned() {
        return Utils.required(cloned, "cloned");
    }

    /**
     * Clone failure detail when <code>cloned</code> is false and the pod was reachable.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code repository} property.
     *
     * @return the value, never null
     */
    public WorkstationRepositoryResponse repository() {
        return Utils.required(repository, "repository");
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
        AddWorkstationRepositoryResponse that = (AddWorkstationRepositoryResponse) o;
        return Objects.equals(cloned, that.cloned)
                && Objects.equals(message, that.message)
                && Objects.equals(repository, that.repository)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cloned, message, repository, additionalProperties);
    }

    @Override
    public String toString() {
        return "AddWorkstationRepositoryResponse{"
                + "cloned="
                + cloned
                + ", message="
                + message
                + ", repository="
                + repository
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AddWorkstationRepositoryResponse}. */
    public static final class Builder {
        private Boolean cloned;
        private JsonField<String> message = JsonField.missing();
        private WorkstationRepositoryResponse repository;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the repository was cloned into the running pod straight away. <code>false</code>
         * means the workstation was not running (or the clone failed, e.g. egress down) — the
         * declared state is saved either way and the entrypoint clones it on the pod's next start.
         *
         * @param cloned the value
         * @return this builder
         */
        public Builder cloned(Boolean cloned) {
            this.cloned = cloned;
            return this;
        }

        /**
         * Clone failure detail when <code>cloned</code> is false and the pod was reachable.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code repository} property.
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(WorkstationRepositoryResponse repository) {
            this.repository = repository;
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
         * The {@code AddWorkstationRepositoryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AddWorkstationRepositoryResponse build() {
            Utils.checkRequired(cloned, "cloned");
            Utils.checkRequired(repository, "repository");
            return new AddWorkstationRepositoryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AddWorkstationRepositoryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AddWorkstationRepositoryResponse fromJson(String json) {
        return Utils.parse(json, AddWorkstationRepositoryResponse.class);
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
