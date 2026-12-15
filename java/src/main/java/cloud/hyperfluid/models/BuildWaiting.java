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
 * A Build waiting for a runner: why, in the scheduler's or the runner's own words, and since when.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuildWaiting {
    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("kind")
    private WaitingKind kind;

    @JsonProperty("runner")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runner = JsonField.missing();

    @JsonProperty("since")
    private OffsetDateTime since;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuildWaiting() {}

    private BuildWaiting(Builder builder) {
        this.detail = builder.detail;
        this.kind = builder.kind;
        this.runner = builder.runner;
        this.since = builder.since;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuildWaiting}.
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
        builder.detail = detail;
        builder.kind = kind;
        builder.runner = runner;
        builder.since = since;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * "0/3 nodes: Insufficient memory", "0/1 runner pod(s) ready", "1 of 1 runners online".
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public WaitingKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The runner the detail is about.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runner() {
        return runner.asOptional();
    }

    /**
     * When the Build was asked of the build repository.
     *
     * @return the value, never null
     */
    public OffsetDateTime since() {
        return Utils.required(since, "since");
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
        BuildWaiting that = (BuildWaiting) o;
        return Objects.equals(detail, that.detail)
                && Objects.equals(kind, that.kind)
                && Objects.equals(runner, that.runner)
                && Objects.equals(since, that.since)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(detail, kind, runner, since, additionalProperties);
    }

    @Override
    public String toString() {
        return "BuildWaiting{"
                + "detail="
                + detail
                + ", kind="
                + kind
                + ", runner="
                + runner
                + ", since="
                + since
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuildWaiting}. */
    public static final class Builder {
        private JsonField<String> detail = JsonField.missing();
        private WaitingKind kind;
        private JsonField<String> runner = JsonField.missing();
        private OffsetDateTime since;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * "0/3 nodes: Insufficient memory", "0/1 runner pod(s) ready", "1 of 1 runners online".
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(WaitingKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The runner the detail is about.
         *
         * @param runner the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runner(String runner) {
            this.runner = JsonField.ofNullable(runner);
            return this;
        }

        /**
         * When the Build was asked of the build repository.
         *
         * @param since the value
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = since;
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
         * The {@code BuildWaiting}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuildWaiting build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(since, "since");
            return new BuildWaiting(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuildWaiting}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuildWaiting fromJson(String json) {
        return Utils.parse(json, BuildWaiting.class);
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
