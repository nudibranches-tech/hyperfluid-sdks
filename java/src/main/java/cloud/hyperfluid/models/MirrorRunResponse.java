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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Last run of a proxy's mirror warm-up.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MirrorRunResponse {
    @JsonProperty("images_failed")
    private Integer imagesFailed;

    @JsonProperty("images_ok")
    private Integer imagesOk;

    @JsonProperty("last_error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastError = JsonField.missing();

    @JsonProperty("last_run_at")
    private OffsetDateTime lastRunAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MirrorRunResponse() {}

    private MirrorRunResponse(Builder builder) {
        this.imagesFailed = builder.imagesFailed;
        this.imagesOk = builder.imagesOk;
        this.lastError = builder.lastError;
        this.lastRunAt = builder.lastRunAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MirrorRunResponse}.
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
        builder.imagesFailed = imagesFailed;
        builder.imagesOk = imagesOk;
        builder.lastError = lastError;
        builder.lastRunAt = lastRunAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code images_failed} property.
     *
     * @return the value, never null
     */
    public Integer imagesFailed() {
        return Utils.required(imagesFailed, "images_failed");
    }

    /**
     * The {@code images_ok} property.
     *
     * @return the value, never null
     */
    public Integer imagesOk() {
        return Utils.required(imagesOk, "images_ok");
    }

    /**
     * First failure of the run; absent when every image synced.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastError() {
        return lastError.asOptional();
    }

    /**
     * The {@code last_run_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastRunAt() {
        return Utils.required(lastRunAt, "last_run_at");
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
        MirrorRunResponse that = (MirrorRunResponse) o;
        return Objects.equals(imagesFailed, that.imagesFailed)
                && Objects.equals(imagesOk, that.imagesOk)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(lastRunAt, that.lastRunAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imagesFailed, imagesOk, lastError, lastRunAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "MirrorRunResponse{"
                + "imagesFailed="
                + imagesFailed
                + ", imagesOk="
                + imagesOk
                + ", lastError="
                + lastError
                + ", lastRunAt="
                + lastRunAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MirrorRunResponse}. */
    public static final class Builder {
        private Integer imagesFailed;
        private Integer imagesOk;
        private JsonField<String> lastError = JsonField.missing();
        private OffsetDateTime lastRunAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code images_failed} property.
         *
         * @param imagesFailed the value
         * @return this builder
         */
        public Builder imagesFailed(Integer imagesFailed) {
            this.imagesFailed = imagesFailed;
            return this;
        }

        /**
         * The {@code images_ok} property.
         *
         * @param imagesOk the value
         * @return this builder
         */
        public Builder imagesOk(Integer imagesOk) {
            this.imagesOk = imagesOk;
            return this;
        }

        /**
         * First failure of the run; absent when every image synced.
         *
         * @param lastError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = JsonField.ofNullable(lastError);
            return this;
        }

        /**
         * The {@code last_run_at} property.
         *
         * @param lastRunAt the value
         * @return this builder
         */
        public Builder lastRunAt(OffsetDateTime lastRunAt) {
            this.lastRunAt = lastRunAt;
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
         * The {@code MirrorRunResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MirrorRunResponse build() {
            Utils.checkRequired(imagesFailed, "images_failed");
            Utils.checkRequired(imagesOk, "images_ok");
            Utils.checkRequired(lastRunAt, "last_run_at");
            return new MirrorRunResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code MirrorRunResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MirrorRunResponse fromJson(String json) {
        return Utils.parse(json, MirrorRunResponse.class);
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
