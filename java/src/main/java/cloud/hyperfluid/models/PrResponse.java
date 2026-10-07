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
public final class PrResponse {
    @JsonProperty("branch")
    private String branch;

    @JsonProperty("number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> number = JsonField.missing();

    @JsonProperty("state")
    private String state;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrResponse() {}

    private PrResponse(Builder builder) {
        this.branch = builder.branch;
        this.number = builder.number;
        this.state = builder.state;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrResponse}.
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
        builder.branch = branch;
        builder.number = number;
        builder.state = state;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Branch the changes were pushed to.
     *
     * @return the value, never null
     */
    public String branch() {
        return Utils.required(branch, "branch");
    }

    /**
     * PR number, parsed from the URL (<code>…/pull/{number}</code>, <code>…/pulls/{number}</code>,
     * or <code>…/-/merge_requests/{number}</code>, which on GitLab is the per-project <code>iid
     * </code>). <code>None</code> when the forge answered with a URL in an unexpected shape.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> number() {
        return number.asOptional();
    }

    /**
     * PR state at creation time. Always <code>OPEN</code> for a freshly created PR; the live state
     * is fetched separately via the PR list.
     *
     * @return the value, never null
     */
    public String state() {
        return Utils.required(state, "state");
    }

    /**
     * Web URL of the pull request the pod opened, or of the merge request on GitLab.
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
        PrResponse that = (PrResponse) o;
        return Objects.equals(branch, that.branch)
                && Objects.equals(number, that.number)
                && Objects.equals(state, that.state)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(branch, number, state, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrResponse{"
                + "branch="
                + branch
                + ", number="
                + number
                + ", state="
                + state
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrResponse}. */
    public static final class Builder {
        private String branch;
        private JsonField<Long> number = JsonField.missing();
        private String state;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Branch the changes were pushed to.
         *
         * @param branch the value
         * @return this builder
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * PR number, parsed from the URL (<code>…/pull/{number}</code>, <code>…/pulls/{number}
         * </code>, or <code>…/-/merge_requests/{number}</code>, which on GitLab is the per-project
         * <code>iid</code>). <code>None</code> when the forge answered with a URL in an unexpected
         * shape.
         *
         * @param number the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder number(Long number) {
            this.number = JsonField.ofNullable(number);
            return this;
        }

        /**
         * PR state at creation time. Always <code>OPEN</code> for a freshly created PR; the live
         * state is fetched separately via the PR list.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * Web URL of the pull request the pod opened, or of the merge request on GitLab.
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
         * The {@code PrResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrResponse build() {
            Utils.checkRequired(branch, "branch");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(url, "url");
            return new PrResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrResponse fromJson(String json) {
        return Utils.parse(json, PrResponse.class);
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
