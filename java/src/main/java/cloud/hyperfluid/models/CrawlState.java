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
 * The discover crawl of <code>main</code>'s Build.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CrawlState {
    @JsonProperty("at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> at = JsonField.missing();

    @JsonProperty("build_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> buildId = JsonField.missing();

    @JsonProperty("commit_sha")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> commitSha = JsonField.missing();

    @JsonProperty("pages")
    private Integer pages;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("state")
    private CrawlStateKind state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CrawlState() {}

    private CrawlState(Builder builder) {
        this.at = builder.at;
        this.buildId = builder.buildId;
        this.commitSha = builder.commitSha;
        this.pages = builder.pages;
        this.reason = builder.reason;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CrawlState}.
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
        builder.at = at;
        builder.buildId = buildId;
        builder.commitSha = commitSha;
        builder.pages = pages;
        builder.reason = reason;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> at() {
        return at.asOptional();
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
     * The commit of <code>main</code> the Build built.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> commitSha() {
        return commitSha.asOptional();
    }

    /**
     * The page templates it found.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> pages() {
        return Optional.ofNullable(pages);
    }

    /**
     * Why it was not asked or failed: <code>no_capture</code>, <code>no_build</code>, <code>
     * build_not_built</code>, <code>screens_captured</code>, <code>build_repo_outdated</code>, or
     * the error in words.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CrawlStateKind state() {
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
        CrawlState that = (CrawlState) o;
        return Objects.equals(at, that.at)
                && Objects.equals(buildId, that.buildId)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(pages, that.pages)
                && Objects.equals(reason, that.reason)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, buildId, commitSha, pages, reason, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "CrawlState{"
                + "at="
                + at
                + ", buildId="
                + buildId
                + ", commitSha="
                + commitSha
                + ", pages="
                + pages
                + ", reason="
                + reason
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CrawlState}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> at = JsonField.missing();
        private JsonField<UUID> buildId = JsonField.missing();
        private JsonField<String> commitSha = JsonField.missing();
        private Integer pages;
        private JsonField<String> reason = JsonField.missing();
        private CrawlStateKind state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = JsonField.ofNullable(at);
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
         * The commit of <code>main</code> the Build built.
         *
         * @param commitSha the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = JsonField.ofNullable(commitSha);
            return this;
        }

        /**
         * The page templates it found.
         *
         * @param pages the value
         * @return this builder
         */
        public Builder pages(Integer pages) {
            this.pages = pages;
            return this;
        }

        /**
         * Why it was not asked or failed: <code>no_capture</code>, <code>no_build</code>, <code>
         * build_not_built</code>, <code>screens_captured</code>, <code>build_repo_outdated</code>,
         * or the error in words.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CrawlStateKind state) {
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
         * The {@code CrawlState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CrawlState build() {
            Utils.checkRequired(state, "state");
            return new CrawlState(this);
        }
    }

    /**
     * Parse {@code json} as {@code CrawlState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CrawlState fromJson(String json) {
        return Utils.parse(json, CrawlState.class);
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
