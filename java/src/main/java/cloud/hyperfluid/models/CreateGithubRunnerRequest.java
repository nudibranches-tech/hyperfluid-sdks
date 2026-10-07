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
 * Request body for creating a <code>GithubRunner</code> pool CR.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateGithubRunnerRequest {
    @JsonProperty("connection")
    private String connection;

    @JsonProperty("egress_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<GithubRunnerEgressModeDto> egressMode = JsonField.missing();

    @JsonProperty("extra_egress_fqdns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> extraEgressFqdns = JsonField.missing();

    @JsonProperty("flavor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunnerFlavorDto> flavor = JsonField.missing();

    @JsonProperty("max_runners")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxRunners = JsonField.missing();

    @JsonProperty("min_runners")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> minRunners = JsonField.missing();

    @JsonProperty("name")
    private String name;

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
    private GithubRunnerScope scope;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateGithubRunnerRequest() {}

    private CreateGithubRunnerRequest(Builder builder) {
        this.connection = builder.connection;
        this.egressMode = builder.egressMode;
        this.extraEgressFqdns = builder.extraEgressFqdns.map(Utils::copyList);
        this.flavor = builder.flavor;
        this.maxRunners = builder.maxRunners;
        this.minRunners = builder.minRunners;
        this.name = builder.name;
        this.runnerGroup = builder.runnerGroup;
        this.runnerImage = builder.runnerImage;
        this.runsOn = builder.runsOn;
        this.scope = builder.scope;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateGithubRunnerRequest}.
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
        builder.egressMode = egressMode;
        builder.extraEgressFqdns = extraEgressFqdns.map(Utils::mutableList);
        builder.flavor = flavor;
        builder.maxRunners = maxRunners;
        builder.minRunners = minRunners;
        builder.name = name;
        builder.runnerGroup = runnerGroup;
        builder.runnerImage = runnerImage;
        builder.runsOn = runsOn;
        builder.scope = scope;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the <code>GithubConnection</code> holding the credential (as returned by the
     * connections API — the leaf name, not the full secret path).
     *
     * @return the value, never null
     */
    public String connection() {
        return Utils.required(connection, "connection");
    }

    /**
     * The {@code egress_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<GithubRunnerEgressModeDto> egressMode() {
        return egressMode.asOptional();
    }

    /**
     * Extra destinations the pool's network policy allows egress to, beyond the built-in GitHub
     * Actions preset. <code>host</code> opens 443/TCP; <code>host:port</code> opens that port
     * instead (<code>deb.debian.org:80</code>, <code>registry.corp.example:5000</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> extraEgressFqdns() {
        return extraEgressFqdns.asOptional();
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
     * Ceiling on concurrent runners. Defaults to 3.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxRunners() {
        return maxRunners.asOptional();
    }

    /**
     * Warm runners kept idle. Defaults to 0 (scale-to-zero).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> minRunners() {
        return minRunners.asOptional();
    }

    /**
     * Pool name — must be a valid DNS-1123 label, at most 45 characters (GitHub's runner scale-set
     * name limit). The value workflows put in <code>runs-on:</code> is the registered scale-set
     * name the operator derives from it and reports back as <code>status.runner_scale_set_name
     * </code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * GitHub runner group (org scope only). Defaults to GitHub's default group.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerGroup() {
        return runnerGroup.asOptional();
    }

    /**
     * Runner container image override. Defaults to the platform-pinned <code>
     * ghcr.io/actions/actions-runner</code> release.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runnerImage() {
        return runnerImage.asOptional();
    }

    /**
     * The name this pool registers under with GitHub — **the value workflows put in <code>runs-on:
     * </code>**, and the only thing GitHub schedules a job on for a runner scale set.
     *
     * <p>Absent (or empty) keeps the name Hyperfluid derives, <code>&lt;name&gt;-&lt;digest&gt;
     * </code>, which is unique across the GitHub org by construction. Setting it trades that for a
     * name you choose (<code>ubuntu-latest</code>, <code>hyperfluid-linux-l</code>, …); the request
     * is rejected with a 409 if another pool on the same GitHub target and runner group already
     * claims it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> runsOn() {
        return runsOn.asOptional();
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public GithubRunnerScope scope() {
        return Utils.required(scope, "scope");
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
        CreateGithubRunnerRequest that = (CreateGithubRunnerRequest) o;
        return Objects.equals(connection, that.connection)
                && Objects.equals(egressMode, that.egressMode)
                && Objects.equals(extraEgressFqdns, that.extraEgressFqdns)
                && Objects.equals(flavor, that.flavor)
                && Objects.equals(maxRunners, that.maxRunners)
                && Objects.equals(minRunners, that.minRunners)
                && Objects.equals(name, that.name)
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
                egressMode,
                extraEgressFqdns,
                flavor,
                maxRunners,
                minRunners,
                name,
                runnerGroup,
                runnerImage,
                runsOn,
                scope,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateGithubRunnerRequest{"
                + "connection="
                + connection
                + ", egressMode="
                + egressMode
                + ", extraEgressFqdns="
                + extraEgressFqdns
                + ", flavor="
                + flavor
                + ", maxRunners="
                + maxRunners
                + ", minRunners="
                + minRunners
                + ", name="
                + name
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

    /** Builds {@link CreateGithubRunnerRequest}. */
    public static final class Builder {
        private String connection;
        private JsonField<GithubRunnerEgressModeDto> egressMode = JsonField.missing();
        private JsonField<List<String>> extraEgressFqdns = JsonField.missing();
        private JsonField<RunnerFlavorDto> flavor = JsonField.missing();
        private JsonField<Integer> maxRunners = JsonField.missing();
        private JsonField<Integer> minRunners = JsonField.missing();
        private String name;
        private JsonField<String> runnerGroup = JsonField.missing();
        private JsonField<String> runnerImage = JsonField.missing();
        private JsonField<String> runsOn = JsonField.missing();
        private GithubRunnerScope scope;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the <code>GithubConnection</code> holding the credential (as returned by the
         * connections API — the leaf name, not the full secret path).
         *
         * @param connection the value
         * @return this builder
         */
        public Builder connection(String connection) {
            this.connection = connection;
            return this;
        }

        /**
         * The {@code egress_mode} property.
         *
         * @param egressMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressMode(GithubRunnerEgressModeDto egressMode) {
            this.egressMode = JsonField.ofNullable(egressMode);
            return this;
        }

        /**
         * Extra destinations the pool's network policy allows egress to, beyond the built-in GitHub
         * Actions preset. <code>host</code> opens 443/TCP; <code>host:port</code> opens that port
         * instead (<code>deb.debian.org:80</code>, <code>registry.corp.example:5000</code>).
         *
         * @param extraEgressFqdns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraEgressFqdns(List<String> extraEgressFqdns) {
            this.extraEgressFqdns = JsonField.ofNullable(Utils.mutableList(extraEgressFqdns));
            return this;
        }

        /**
         * Adds an item to {@code extra_egress_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraEgressFqdnsItem(String item) {
            List<String> items = this.extraEgressFqdns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.extraEgressFqdns = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * Ceiling on concurrent runners. Defaults to 3.
         *
         * @param maxRunners the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxRunners(Integer maxRunners) {
            this.maxRunners = JsonField.ofNullable(maxRunners);
            return this;
        }

        /**
         * Warm runners kept idle. Defaults to 0 (scale-to-zero).
         *
         * @param minRunners the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minRunners(Integer minRunners) {
            this.minRunners = JsonField.ofNullable(minRunners);
            return this;
        }

        /**
         * Pool name — must be a valid DNS-1123 label, at most 45 characters (GitHub's runner
         * scale-set name limit). The value workflows put in <code>runs-on:</code> is the registered
         * scale-set name the operator derives from it and reports back as <code>
         * status.runner_scale_set_name</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * GitHub runner group (org scope only). Defaults to GitHub's default group.
         *
         * @param runnerGroup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerGroup(String runnerGroup) {
            this.runnerGroup = JsonField.ofNullable(runnerGroup);
            return this;
        }

        /**
         * Runner container image override. Defaults to the platform-pinned <code>
         * ghcr.io/actions/actions-runner</code> release.
         *
         * @param runnerImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runnerImage(String runnerImage) {
            this.runnerImage = JsonField.ofNullable(runnerImage);
            return this;
        }

        /**
         * The name this pool registers under with GitHub — **the value workflows put in <code>
         * runs-on:</code>**, and the only thing GitHub schedules a job on for a runner scale set.
         *
         * <p>Absent (or empty) keeps the name Hyperfluid derives, <code>&lt;name&gt;-&lt;digest&gt;
         * </code>, which is unique across the GitHub org by construction. Setting it trades that
         * for a name you choose (<code>ubuntu-latest</code>, <code>hyperfluid-linux-l</code>, …);
         * the request is rejected with a 409 if another pool on the same GitHub target and runner
         * group already claims it.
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
         * @param scope the value
         * @return this builder
         */
        public Builder scope(GithubRunnerScope scope) {
            this.scope = scope;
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
         * The {@code CreateGithubRunnerRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateGithubRunnerRequest build() {
            Utils.checkRequired(connection, "connection");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(scope, "scope");
            return new CreateGithubRunnerRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateGithubRunnerRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateGithubRunnerRequest fromJson(String json) {
        return Utils.parse(json, CreateGithubRunnerRequest.class);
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
