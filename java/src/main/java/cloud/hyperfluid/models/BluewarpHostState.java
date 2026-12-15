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
 * A Bluewarp desktop's host, from its last verified status.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BluewarpHostState {
    @JsonProperty("codec")
    private BluewarpCodecState codec;

    @JsonProperty("reachable")
    private Boolean reachable;

    @JsonProperty("session")
    private BluewarpSessionState session;

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BluewarpHostState() {}

    private BluewarpHostState(Builder builder) {
        this.codec = builder.codec;
        this.reachable = builder.reachable;
        this.session = builder.session;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BluewarpHostState}.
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
        builder.codec = codec;
        builder.reachable = reachable;
        builder.session = session;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code codec} property.
     *
     * @return the value, never null
     */
    public BluewarpCodecState codec() {
        return Utils.required(codec, "codec");
    }

    /**
     * A status signed by the desktop's identity was verified within two polls.
     *
     * @return the value, never null
     */
    public Boolean reachable() {
        return Utils.required(reachable, "reachable");
    }

    /**
     * The {@code session} property.
     *
     * @return the value, never null
     */
    public BluewarpSessionState session() {
        return Utils.required(session, "session");
    }

    /**
     * The {@code version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> version() {
        return version.asOptional();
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
        BluewarpHostState that = (BluewarpHostState) o;
        return Objects.equals(codec, that.codec)
                && Objects.equals(reachable, that.reachable)
                && Objects.equals(session, that.session)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codec, reachable, session, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "BluewarpHostState{"
                + "codec="
                + codec
                + ", reachable="
                + reachable
                + ", session="
                + session
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BluewarpHostState}. */
    public static final class Builder {
        private BluewarpCodecState codec;
        private Boolean reachable;
        private BluewarpSessionState session;
        private JsonField<String> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code codec} property.
         *
         * @param codec the value
         * @return this builder
         */
        public Builder codec(BluewarpCodecState codec) {
            this.codec = codec;
            return this;
        }

        /**
         * A status signed by the desktop's identity was verified within two polls.
         *
         * @param reachable the value
         * @return this builder
         */
        public Builder reachable(Boolean reachable) {
            this.reachable = reachable;
            return this;
        }

        /**
         * The {@code session} property.
         *
         * @param session the value
         * @return this builder
         */
        public Builder session(BluewarpSessionState session) {
            this.session = session;
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(String version) {
            this.version = JsonField.ofNullable(version);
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
         * The {@code BluewarpHostState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BluewarpHostState build() {
            Utils.checkRequired(codec, "codec");
            Utils.checkRequired(reachable, "reachable");
            Utils.checkRequired(session, "session");
            return new BluewarpHostState(this);
        }
    }

    /**
     * Parse {@code json} as {@code BluewarpHostState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BluewarpHostState fromJson(String json) {
        return Utils.parse(json, BluewarpHostState.class);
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
