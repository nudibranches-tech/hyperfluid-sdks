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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ScmPodCheck {
    @JsonProperty("image_has_token_shim")
    private Boolean imageHasTokenShim;

    @JsonProperty("repositories")
    private List<ScmPodRepoCheck> repositories;

    @JsonProperty("state")
    private ScmPodState state;

    @JsonProperty("token_current")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> tokenCurrent = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScmPodCheck() {}

    private ScmPodCheck(Builder builder) {
        this.imageHasTokenShim = builder.imageHasTokenShim;
        this.repositories = Utils.copyList(builder.repositories);
        this.state = builder.state;
        this.tokenCurrent = builder.tokenCurrent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScmPodCheck}.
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
        builder.imageHasTokenShim = imageHasTokenShim;
        builder.repositories = Utils.mutableList(repositories);
        builder.state = state;
        builder.tokenCurrent = tokenCurrent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The image has the <code>gh</code>/<code>glab</code> shim that re-reads the token file.
     *
     * @return the value, never null
     */
    public Boolean imageHasTokenShim() {
        return Utils.required(imageHasTokenShim, "image_has_token_shim");
    }

    /**
     * The {@code repositories} property.
     *
     * @return the value, never null
     */
    public List<ScmPodRepoCheck> repositories() {
        return Utils.required(repositories, "repositories");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public ScmPodState state() {
        return Utils.required(state, "state");
    }

    /**
     * Whether the token in the pod is the stored one. <code>None</code> for a minted token, or when
     * the pod could not say.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> tokenCurrent() {
        return tokenCurrent.asOptional();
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
        ScmPodCheck that = (ScmPodCheck) o;
        return Objects.equals(imageHasTokenShim, that.imageHasTokenShim)
                && Objects.equals(repositories, that.repositories)
                && Objects.equals(state, that.state)
                && Objects.equals(tokenCurrent, that.tokenCurrent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                imageHasTokenShim, repositories, state, tokenCurrent, additionalProperties);
    }

    @Override
    public String toString() {
        return "ScmPodCheck{"
                + "imageHasTokenShim="
                + imageHasTokenShim
                + ", repositories="
                + repositories
                + ", state="
                + state
                + ", tokenCurrent="
                + tokenCurrent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScmPodCheck}. */
    public static final class Builder {
        private Boolean imageHasTokenShim;
        private List<ScmPodRepoCheck> repositories;
        private ScmPodState state;
        private JsonField<Boolean> tokenCurrent = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The image has the <code>gh</code>/<code>glab</code> shim that re-reads the token file.
         *
         * @param imageHasTokenShim the value
         * @return this builder
         */
        public Builder imageHasTokenShim(Boolean imageHasTokenShim) {
            this.imageHasTokenShim = imageHasTokenShim;
            return this;
        }

        /**
         * The {@code repositories} property.
         *
         * @param repositories the value
         * @return this builder
         */
        public Builder repositories(List<ScmPodRepoCheck> repositories) {
            this.repositories = Utils.mutableList(repositories);
            return this;
        }

        /**
         * Adds an item to {@code repositories}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRepositoriesItem(ScmPodRepoCheck item) {
            if (this.repositories == null) {
                this.repositories = new ArrayList<>();
            }
            this.repositories.add(item);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(ScmPodState state) {
            this.state = state;
            return this;
        }

        /**
         * Whether the token in the pod is the stored one. <code>None</code> for a minted token, or
         * when the pod could not say.
         *
         * @param tokenCurrent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tokenCurrent(Boolean tokenCurrent) {
            this.tokenCurrent = JsonField.ofNullable(tokenCurrent);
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
         * The {@code ScmPodCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScmPodCheck build() {
            Utils.checkRequired(imageHasTokenShim, "image_has_token_shim");
            Utils.checkRequired(repositories, "repositories");
            Utils.checkRequired(state, "state");
            return new ScmPodCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScmPodCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScmPodCheck fromJson(String json) {
        return Utils.parse(json, ScmPodCheck.class);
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
