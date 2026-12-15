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
import java.util.UUID;

/**
 * The running Preview of a Change: its own app, built from one Build, seeded with sample data.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewView {
    @JsonProperty("app_slug")
    private String appSlug;

    @JsonProperty("build_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> buildId = JsonField.missing();

    @JsonProperty("commit_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitSha = JsonField.missing();

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("last_build_at")
    private OffsetDateTime lastBuildAt;

    @JsonProperty("state")
    private PreviewState state;

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewView() {}

    private PreviewView(Builder builder) {
        this.appSlug = builder.appSlug;
        this.buildId = builder.buildId;
        this.commitSha = builder.commitSha;
        this.error = builder.error;
        this.lastBuildAt = builder.lastBuildAt;
        this.state = builder.state;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewView}.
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
        builder.appSlug = appSlug;
        builder.buildId = buildId;
        builder.commitSha = commitSha;
        builder.error = error;
        builder.lastBuildAt = lastBuildAt;
        builder.state = state;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The app's name: <code>&lt;slug&gt;-c&lt;n&gt;</code>.
     *
     * @return the value, never null
     */
    public String appSlug() {
        return Utils.required(appSlug, "app_slug");
    }

    /**
     * The {@code build_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> buildId() {
        return buildId.asOptional();
    }

    /**
     * The commit the Build behind it built.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitSha() {
        return commitSha.asOptional();
    }

    /**
     * What went wrong, with the app's last events, when it failed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code last_build_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastBuildAt() {
        return Utils.required(lastBuildAt, "last_build_at");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public PreviewState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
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
        PreviewView that = (PreviewView) o;
        return Objects.equals(appSlug, that.appSlug)
                && Objects.equals(buildId, that.buildId)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(error, that.error)
                && Objects.equals(lastBuildAt, that.lastBuildAt)
                && Objects.equals(state, that.state)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appSlug, buildId, commitSha, error, lastBuildAt, state, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewView{"
                + "appSlug="
                + appSlug
                + ", buildId="
                + buildId
                + ", commitSha="
                + commitSha
                + ", error="
                + error
                + ", lastBuildAt="
                + lastBuildAt
                + ", state="
                + state
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewView}. */
    public static final class Builder {
        private String appSlug;
        private JsonField<UUID> buildId = JsonField.missing();
        private JsonField<String> commitSha = JsonField.missing();
        private JsonField<String> error = JsonField.missing();
        private OffsetDateTime lastBuildAt;
        private PreviewState state;
        private JsonField<String> url = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The app's name: <code>&lt;slug&gt;-c&lt;n&gt;</code>.
         *
         * @param appSlug the value
         * @return this builder
         */
        public Builder appSlug(String appSlug) {
            this.appSlug = appSlug;
            return this;
        }

        /**
         * The {@code build_id} property.
         *
         * @param buildId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = JsonField.ofNullable(buildId);
            return this;
        }

        /**
         * The commit the Build behind it built.
         *
         * @param commitSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = JsonField.ofNullable(commitSha);
            return this;
        }

        /**
         * What went wrong, with the app's last events, when it failed.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code last_build_at} property.
         *
         * @param lastBuildAt the value
         * @return this builder
         */
        public Builder lastBuildAt(OffsetDateTime lastBuildAt) {
            this.lastBuildAt = lastBuildAt;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(PreviewState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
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
         * The {@code PreviewView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewView build() {
            Utils.checkRequired(appSlug, "app_slug");
            Utils.checkRequired(lastBuildAt, "last_build_at");
            Utils.checkRequired(state, "state");
            return new PreviewView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewView fromJson(String json) {
        return Utils.parse(json, PreviewView.class);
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
