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
public final class DataDockInternetExposureResponse {
    @JsonProperty("desired_exposed")
    private Boolean desiredExposed;

    @JsonProperty("enforced_exposed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> enforcedExposed = JsonField.missing();

    @JsonProperty("expose_to_internet")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exposeToInternet = JsonField.missing();

    @JsonProperty("state")
    private InternetExposureState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DataDockInternetExposureResponse() {}

    private DataDockInternetExposureResponse(Builder builder) {
        this.desiredExposed = builder.desiredExposed;
        this.enforcedExposed = builder.enforcedExposed;
        this.exposeToInternet = builder.exposeToInternet;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DataDockInternetExposureResponse}.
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
        builder.desiredExposed = desiredExposed;
        builder.enforcedExposed = enforcedExposed;
        builder.exposeToInternet = exposeToInternet;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the operator resolves that to — the REQUESTED state. An unset toggle resolves to <code>
     * true</code>, so every Data Dock created before the toggle existed stays public. Never render
     * a security claim off this alone: it says what was asked for, not what exists.
     *
     * @return the value, never null
     */
    public Boolean desiredExposed() {
        return Utils.required(desiredExposed, "desired_exposed");
    }

    /**
     * <code>DataDockStatus.exposed_to_internet</code>: what the operator's last successful
     * reconcile actually left in place. <code>null</code> on a dock that has not reconciled since
     * the field was introduced.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> enforcedExposed() {
        return enforcedExposed.asOptional();
    }

    /**
     * The spec value as written: <code>null</code> when the toggle was never set. Distinguishing
     * "never set" from "set to true" is what lets the operator keep a resolved default out of the
     * spec.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exposeToInternet() {
        return exposeToInternet.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public InternetExposureState state() {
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
        DataDockInternetExposureResponse that = (DataDockInternetExposureResponse) o;
        return Objects.equals(desiredExposed, that.desiredExposed)
                && Objects.equals(enforcedExposed, that.enforcedExposed)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                desiredExposed, enforcedExposed, exposeToInternet, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "DataDockInternetExposureResponse{"
                + "desiredExposed="
                + desiredExposed
                + ", enforcedExposed="
                + enforcedExposed
                + ", exposeToInternet="
                + exposeToInternet
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DataDockInternetExposureResponse}. */
    public static final class Builder {
        private Boolean desiredExposed;
        private JsonField<Boolean> enforcedExposed = JsonField.missing();
        private JsonField<Boolean> exposeToInternet = JsonField.missing();
        private InternetExposureState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the operator resolves that to — the REQUESTED state. An unset toggle resolves to
         * <code>true</code>, so every Data Dock created before the toggle existed stays public.
         * Never render a security claim off this alone: it says what was asked for, not what
         * exists.
         *
         * @param desiredExposed the value
         * @return this builder
         */
        public Builder desiredExposed(Boolean desiredExposed) {
            this.desiredExposed = desiredExposed;
            return this;
        }

        /**
         * <code>DataDockStatus.exposed_to_internet</code>: what the operator's last successful
         * reconcile actually left in place. <code>null</code> on a dock that has not reconciled
         * since the field was introduced.
         *
         * @param enforcedExposed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder enforcedExposed(Boolean enforcedExposed) {
            this.enforcedExposed = JsonField.ofNullable(enforcedExposed);
            return this;
        }

        /**
         * The spec value as written: <code>null</code> when the toggle was never set.
         * Distinguishing "never set" from "set to true" is what lets the operator keep a resolved
         * default out of the spec.
         *
         * @param exposeToInternet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = JsonField.ofNullable(exposeToInternet);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(InternetExposureState state) {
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
         * The {@code DataDockInternetExposureResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DataDockInternetExposureResponse build() {
            Utils.checkRequired(desiredExposed, "desired_exposed");
            Utils.checkRequired(state, "state");
            return new DataDockInternetExposureResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DataDockInternetExposureResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DataDockInternetExposureResponse fromJson(String json) {
        return Utils.parse(json, DataDockInternetExposureResponse.class);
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
