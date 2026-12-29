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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppArgocdResponse {
    @JsonProperty("application")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdApplicationDetail> application = JsonField.missing();

    @JsonProperty("state")
    private ContainerAppArgocdState state;

    @JsonProperty("tracked_instance")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trackedInstance = JsonField.missing();

    @JsonProperty("unresolved_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdUnresolvedReason> unresolvedReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppArgocdResponse() {}

    private ContainerAppArgocdResponse(Builder builder) {
        this.application = builder.application;
        this.state = builder.state;
        this.trackedInstance = builder.trackedInstance;
        this.unresolvedReason = builder.unresolvedReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppArgocdResponse}.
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
        builder.application = application;
        builder.state = state;
        builder.trackedInstance = trackedInstance;
        builder.unresolvedReason = unresolvedReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code application} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdApplicationDetail> application() {
        return application.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public ContainerAppArgocdState state() {
        return Utils.required(state, "state");
    }

    /**
     * Name of the Argo CD application that tracks this app. Absent when none does.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trackedInstance() {
        return trackedInstance.asOptional();
    }

    /**
     * The {@code unresolved_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdUnresolvedReason> unresolvedReason() {
        return unresolvedReason.asOptional();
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
        ContainerAppArgocdResponse that = (ContainerAppArgocdResponse) o;
        return Objects.equals(application, that.application)
                && Objects.equals(state, that.state)
                && Objects.equals(trackedInstance, that.trackedInstance)
                && Objects.equals(unresolvedReason, that.unresolvedReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                application, state, trackedInstance, unresolvedReason, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppArgocdResponse{"
                + "application="
                + application
                + ", state="
                + state
                + ", trackedInstance="
                + trackedInstance
                + ", unresolvedReason="
                + unresolvedReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppArgocdResponse}. */
    public static final class Builder {
        private JsonField<ArgocdApplicationDetail> application = JsonField.missing();
        private ContainerAppArgocdState state;
        private JsonField<String> trackedInstance = JsonField.missing();
        private JsonField<ArgocdUnresolvedReason> unresolvedReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code application} property.
         *
         * @param application the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder application(ArgocdApplicationDetail application) {
            this.application = JsonField.ofNullable(application);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(ContainerAppArgocdState state) {
            this.state = state;
            return this;
        }

        /**
         * Name of the Argo CD application that tracks this app. Absent when none does.
         *
         * @param trackedInstance the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trackedInstance(String trackedInstance) {
            this.trackedInstance = JsonField.ofNullable(trackedInstance);
            return this;
        }

        /**
         * The {@code unresolved_reason} property.
         *
         * @param unresolvedReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unresolvedReason(ArgocdUnresolvedReason unresolvedReason) {
            this.unresolvedReason = JsonField.ofNullable(unresolvedReason);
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
         * The {@code ContainerAppArgocdResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppArgocdResponse build() {
            Utils.checkRequired(state, "state");
            return new ContainerAppArgocdResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppArgocdResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppArgocdResponse fromJson(String json) {
        return Utils.parse(json, ContainerAppArgocdResponse.class);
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
