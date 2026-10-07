// This file is @generated
package cloud.hyperfluid.models;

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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrSummary {
    @JsonProperty("checks")
    private PrChecks checks;

    @JsonProperty("from_workstation")
    private Boolean fromWorkstation;

    @JsonProperty("head_ref")
    private String headRef;

    @JsonProperty("number")
    private Long number;

    @JsonProperty("state")
    private String state;

    @JsonProperty("title")
    private String title;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrSummary() {}

    private PrSummary(Builder builder) {
        this.checks = builder.checks;
        this.fromWorkstation = builder.fromWorkstation;
        this.headRef = builder.headRef;
        this.number = builder.number;
        this.state = builder.state;
        this.title = builder.title;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrSummary}.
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
        builder.checks = checks;
        builder.fromWorkstation = fromWorkstation;
        builder.headRef = headRef;
        builder.number = number;
        builder.state = state;
        builder.title = title;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code checks} property.
     *
     * @return the value, never null
     */
    public PrChecks checks() {
        return Utils.required(checks, "checks");
    }

    /**
     * Whether this PR was opened from a Hyperfluid workstation (branch prefix <code>hf/</code>), so
     * the UI can surface "your" PRs first.
     *
     * @return the value, never null
     */
    public Boolean fromWorkstation() {
        return Utils.required(fromWorkstation, "from_workstation");
    }

    /**
     * Source branch (<code>headRefName</code>).
     *
     * @return the value, never null
     */
    public String headRef() {
        return Utils.required(headRef, "head_ref");
    }

    /**
     * The {@code number} property.
     *
     * @return the value, never null
     */
    public Long number() {
        return Utils.required(number, "number");
    }

    /**
     * <code>OPEN</code>, <code>MERGED</code>, or <code>CLOSED</code>: GitHub's uppercase state,
     * which the other providers' arms map onto so the UI reads one vocabulary. A GitLab merge
     * request GitLab is merging right now (<code>locked</code>) reports <code>OPEN</code>.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code url} property.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        PrSummary that = (PrSummary) o;
        return Objects.equals(checks, that.checks)
                && Objects.equals(fromWorkstation, that.fromWorkstation)
                && Objects.equals(headRef, that.headRef)
                && Objects.equals(number, that.number)
                && Objects.equals(state, that.state)
                && Objects.equals(title, that.title)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                checks, fromWorkstation, headRef, number, state, title, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrSummary{"
                + "checks="
                + checks
                + ", fromWorkstation="
                + fromWorkstation
                + ", headRef="
                + headRef
                + ", number="
                + number
                + ", state="
                + state
                + ", title="
                + title
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrSummary}. */
    public static final class Builder {
        private PrChecks checks;
        private Boolean fromWorkstation;
        private String headRef;
        private Long number;
        private String state;
        private String title;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code checks} property.
         *
         * @param checks the value
         * @return this builder
         */
        public Builder checks(PrChecks checks) {
            this.checks = checks;
            return this;
        }

        /**
         * Whether this PR was opened from a Hyperfluid workstation (branch prefix <code>hf/</code>
         * ), so the UI can surface "your" PRs first.
         *
         * @param fromWorkstation the value
         * @return this builder
         */
        public Builder fromWorkstation(Boolean fromWorkstation) {
            this.fromWorkstation = fromWorkstation;
            return this;
        }

        /**
         * Source branch (<code>headRefName</code>).
         *
         * @param headRef the value
         * @return this builder
         */
        public Builder headRef(String headRef) {
            this.headRef = headRef;
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(Long number) {
            this.number = number;
            return this;
        }

        /**
         * <code>OPEN</code>, <code>MERGED</code>, or <code>CLOSED</code>: GitHub's uppercase state,
         * which the other providers' arms map onto so the UI reads one vocabulary. A GitLab merge
         * request GitLab is merging right now (<code>locked</code>) reports <code>OPEN</code>.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code url} property.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code PrSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrSummary build() {
            Utils.checkRequired(checks, "checks");
            Utils.checkRequired(fromWorkstation, "from_workstation");
            Utils.checkRequired(headRef, "head_ref");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(url, "url");
            return new PrSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrSummary fromJson(String json) {
        return Utils.parse(json, PrSummary.class);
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
