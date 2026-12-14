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
 * What the live app says about the pinned release.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Observation {
    @JsonProperty("app")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunningApp> app = JsonField.missing();

    @JsonProperty("foreign")
    private List<String> foreign;

    @JsonProperty("observed_hash")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> observedHash = JsonField.missing();

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("state")
    private ObservationState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Observation() {}

    private Observation(Builder builder) {
        this.app = builder.app;
        this.foreign = Utils.copyList(builder.foreign);
        this.observedHash = builder.observedHash;
        this.ready = builder.ready;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Observation}.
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
        builder.app = app;
        builder.foreign = Utils.mutableList(foreign);
        builder.observedHash = observedHash;
        builder.ready = ready;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code app} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunningApp> app() {
        return app.asOptional();
    }

    /**
     * What the app carries beyond the release (an init container, a secret mount, another env var
     * or port).
     *
     * @return the value, never null
     */
    public List<String> foreign() {
        return Utils.required(foreign, "foreign");
    }

    /**
     * The {@code observed_hash} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> observedHash() {
        return observedHash.asOptional();
    }

    /**
     * The app reports Ready with an updated replica ready.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public ObservationState state() {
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
        Observation that = (Observation) o;
        return Objects.equals(app, that.app)
                && Objects.equals(foreign, that.foreign)
                && Objects.equals(observedHash, that.observedHash)
                && Objects.equals(ready, that.ready)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(app, foreign, observedHash, ready, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "Observation{"
                + "app="
                + app
                + ", foreign="
                + foreign
                + ", observedHash="
                + observedHash
                + ", ready="
                + ready
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Observation}. */
    public static final class Builder {
        private JsonField<RunningApp> app = JsonField.missing();
        private List<String> foreign;
        private JsonField<String> observedHash = JsonField.missing();
        private Boolean ready;
        private ObservationState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code app} property.
         *
         * @param app the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder app(RunningApp app) {
            this.app = JsonField.ofNullable(app);
            return this;
        }

        /**
         * What the app carries beyond the release (an init container, a secret mount, another env
         * var or port).
         *
         * @param foreign the value
         * @return this builder
         */
        public Builder foreign(List<String> foreign) {
            this.foreign = Utils.mutableList(foreign);
            return this;
        }

        /**
         * Adds an item to {@code foreign}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addForeignItem(String item) {
            if (this.foreign == null) {
                this.foreign = new ArrayList<>();
            }
            this.foreign.add(item);
            return this;
        }

        /**
         * The {@code observed_hash} property.
         *
         * @param observedHash the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder observedHash(String observedHash) {
            this.observedHash = JsonField.ofNullable(observedHash);
            return this;
        }

        /**
         * The app reports Ready with an updated replica ready.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(ObservationState state) {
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
         * The {@code Observation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Observation build() {
            Utils.checkRequired(foreign, "foreign");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(state, "state");
            return new Observation(this);
        }
    }

    /**
     * Parse {@code json} as {@code Observation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Observation fromJson(String json) {
        return Utils.parse(json, Observation.class);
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
