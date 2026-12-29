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
 * Request body for editing a <code>GithubRunner</code> pool in place.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateGithubRunnerRequest {
    @JsonProperty("connection")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> connection = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("flavor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunnerFlavorDto> flavor = JsonField.missing();

    @JsonProperty("max_runners")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxRunners = JsonField.missing();

    @JsonProperty("min_runners")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> minRunners = JsonField.missing();

    @JsonProperty("runner_group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerGroup = JsonField.missing();

    @JsonProperty("runner_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runnerImage = JsonField.missing();

    @JsonProperty("runs_on")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> runsOn = JsonField.missing();

    @JsonProperty("scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GithubRunnerScope> scope = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateGithubRunnerRequest() {}

    private UpdateGithubRunnerRequest(Builder builder) {
        this.connection = builder.connection;
        this.egress = builder.egress;
        this.flavor = builder.flavor;
        this.maxRunners = builder.maxRunners;
        this.minRunners = builder.minRunners;
        this.runnerGroup = builder.runnerGroup;
        this.runnerImage = builder.runnerImage;
        this.runsOn = builder.runsOn;
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateGithubRunnerRequest}.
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
        builder.connection = connection;
        builder.egress = egress;
        builder.flavor = flavor;
        builder.maxRunners = maxRunners;
        builder.minRunners = minRunners;
        builder.runnerGroup = runnerGroup;
        builder.runnerImage = runnerImage;
        builder.runsOn = runsOn;
        builder.scope = scope;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Move the pool to a different <code>GithubConnection</code> — the leaf name, same value <code>
     * CreateGithubRunnerRequest.connection</code> takes. Used to swap in a rotated credential
     * without deregistering the scale set. The new connection must point at the same GitHub host as
     * the current one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> connection() {
        return connection.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * The {@code flavor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunnerFlavorDto> flavor() {
        return flavor.asOptional();
    }

    /**
     * New concurrency ceiling. Live resize, same as <code>min_runners</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxRunners() {
        return maxRunners.asOptional();
    }

    /**
     * New warm-runner floor. Applied without recreating pods.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> minRunners() {
        return minRunners.asOptional();
    }

    /**
     * New GitHub runner group (org scope only). Send <code>""</code> to fall back to GitHub's
     * default group.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerGroup() {
        return runnerGroup.asOptional();
    }

    /**
     * New runner container image. Rolls the runner template, same as <code>flavor</code>. Send
     * <code>""</code> to go back to the platform-pinned default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerImage() {
        return runnerImage.asOptional();
    }

    /**
     * New <code>runs-on:</code> name. Send <code>""</code> to go back to the name Hyperfluid
     * derives from the pool name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runsOn() {
        return runsOn.asOptional();
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GithubRunnerScope> scope() {
        return scope.asOptional();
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
        UpdateGithubRunnerRequest that = (UpdateGithubRunnerRequest) o;
        return Objects.equals(connection, that.connection)
                && Objects.equals(egress, that.egress)
                && Objects.equals(flavor, that.flavor)
                && Objects.equals(maxRunners, that.maxRunners)
                && Objects.equals(minRunners, that.minRunners)
                && Objects.equals(runnerGroup, that.runnerGroup)
                && Objects.equals(runnerImage, that.runnerImage)
                && Objects.equals(runsOn, that.runsOn)
                && Objects.equals(scope, that.scope)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connection,
                egress,
                flavor,
                maxRunners,
                minRunners,
                runnerGroup,
                runnerImage,
                runsOn,
                scope,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateGithubRunnerRequest{"
                + "connection="
                + connection
                + ", egress="
                + egress
                + ", flavor="
                + flavor
                + ", maxRunners="
                + maxRunners
                + ", minRunners="
                + minRunners
                + ", runnerGroup="
                + runnerGroup
                + ", runnerImage="
                + runnerImage
                + ", runsOn="
                + runsOn
                + ", scope="
                + scope
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateGithubRunnerRequest}. */
    public static final class Builder {
        private JsonField<String> connection = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<RunnerFlavorDto> flavor = JsonField.missing();
        private JsonField<Integer> maxRunners = JsonField.missing();
        private JsonField<Integer> minRunners = JsonField.missing();
        private JsonField<String> runnerGroup = JsonField.missing();
        private JsonField<String> runnerImage = JsonField.missing();
        private JsonField<String> runsOn = JsonField.missing();
        private JsonField<GithubRunnerScope> scope = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Move the pool to a different <code>GithubConnection</code> — the leaf name, same value
         * <code>CreateGithubRunnerRequest.connection</code> takes. Used to swap in a rotated
         * credential without deregistering the scale set. The new connection must point at the same
         * GitHub host as the current one.
         *
         * @param connection the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder connection(String connection) {
            this.connection = JsonField.ofNullable(connection);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * The {@code flavor} property.
         *
         * @param flavor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder flavor(RunnerFlavorDto flavor) {
            this.flavor = JsonField.ofNullable(flavor);
            return this;
        }

        /**
         * New concurrency ceiling. Live resize, same as <code>min_runners</code>.
         *
         * @param maxRunners the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxRunners(Integer maxRunners) {
            this.maxRunners = JsonField.ofNullable(maxRunners);
            return this;
        }

        /**
         * New warm-runner floor. Applied without recreating pods.
         *
         * @param minRunners the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minRunners(Integer minRunners) {
            this.minRunners = JsonField.ofNullable(minRunners);
            return this;
        }

        /**
         * New GitHub runner group (org scope only). Send <code>""</code> to fall back to GitHub's
         * default group.
         *
         * @param runnerGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerGroup(String runnerGroup) {
            this.runnerGroup = JsonField.ofNullable(runnerGroup);
            return this;
        }

        /**
         * New runner container image. Rolls the runner template, same as <code>flavor</code>. Send
         * <code>""</code> to go back to the platform-pinned default.
         *
         * @param runnerImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerImage(String runnerImage) {
            this.runnerImage = JsonField.ofNullable(runnerImage);
            return this;
        }

        /**
         * New <code>runs-on:</code> name. Send <code>""</code> to go back to the name Hyperfluid
         * derives from the pool name.
         *
         * @param runsOn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runsOn(String runsOn) {
            this.runsOn = JsonField.ofNullable(runsOn);
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scope(GithubRunnerScope scope) {
            this.scope = JsonField.ofNullable(scope);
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
         * The {@code UpdateGithubRunnerRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateGithubRunnerRequest build() {
            return new UpdateGithubRunnerRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateGithubRunnerRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateGithubRunnerRequest fromJson(String json) {
        return Utils.parse(json, UpdateGithubRunnerRequest.class);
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
