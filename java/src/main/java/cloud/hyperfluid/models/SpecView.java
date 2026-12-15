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
 * The Spec of a product at one commit, read from its repository.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpecView {
    @JsonProperty("capabilities")
    private List<CapabilityView> capabilities;

    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("drift")
    private List<String> drift;

    @JsonProperty("edges")
    private List<Edge> edges;

    @JsonProperty("examples")
    private List<ExampleState> examples;

    @JsonProperty("files")
    private List<SpecFile> files;

    @JsonProperty("interfaces")
    private List<Interface> interfaces;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("items")
    private List<ItemRecord> items;

    @JsonProperty("origins")
    private List<ItemOrigin> origins;

    @JsonProperty("parts")
    private List<PartView> parts;

    @JsonProperty("resources")
    private List<Resource> resources;

    @JsonProperty("spec")
    private Spec spec;

    @JsonProperty("spec_hash")
    private String specHash;

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    @JsonProperty("versions")
    private List<Integer> versions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpecView() {}

    private SpecView(Builder builder) {
        this.capabilities = Utils.copyList(builder.capabilities);
        this.commitSha = builder.commitSha;
        this.drift = Utils.copyList(builder.drift);
        this.edges = Utils.copyList(builder.edges);
        this.examples = Utils.copyList(builder.examples);
        this.files = Utils.copyList(builder.files);
        this.interfaces = Utils.copyList(builder.interfaces);
        this.issues = Utils.copyList(builder.issues);
        this.items = Utils.copyList(builder.items);
        this.origins = Utils.copyList(builder.origins);
        this.parts = Utils.copyList(builder.parts);
        this.resources = Utils.copyList(builder.resources);
        this.spec = builder.spec;
        this.specHash = builder.specHash;
        this.version = builder.version;
        this.versions = Utils.copyList(builder.versions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpecView}.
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
        builder.capabilities = Utils.mutableList(capabilities);
        builder.commitSha = commitSha;
        builder.drift = Utils.mutableList(drift);
        builder.edges = Utils.mutableList(edges);
        builder.examples = Utils.mutableList(examples);
        builder.files = Utils.mutableList(files);
        builder.interfaces = Utils.mutableList(interfaces);
        builder.issues = Utils.mutableList(issues);
        builder.items = Utils.mutableList(items);
        builder.origins = Utils.mutableList(origins);
        builder.parts = Utils.mutableList(parts);
        builder.resources = Utils.mutableList(resources);
        builder.spec = spec;
        builder.specHash = specHash;
        builder.version = version;
        builder.versions = Utils.mutableList(versions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code capabilities} property.
     *
     * @return the value, never null
     */
    public List<CapabilityView> capabilities() {
        return Utils.required(capabilities, "capabilities");
    }

    /**
     * The commit the Spec was read at.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
    }

    /**
     * Where the Parts <code>yggdrasil.yaml</code> builds and the Parts <code>nodes.yaml</code>
     * declares differ, one line each (<code>parts_drift</code>). Shown beside the Spec; it never
     * blocks a Change.
     *
     * @return the value, never null
     */
    public List<String> drift() {
        return Utils.required(drift, "drift");
    }

    /**
     * The {@code edges} property.
     *
     * @return the value, never null
     */
    public List<Edge> edges() {
        return Utils.required(edges, "edges");
    }

    /**
     * What the runs of Preview say about each Example: only a run the console made makes one
     * Checked.
     *
     * @return the value, never null
     */
    public List<ExampleState> examples() {
        return Utils.required(examples, "examples");
    }

    /**
     * The {@code files} property.
     *
     * @return the value, never null
     */
    public List<SpecFile> files() {
        return Utils.required(files, "files");
    }

    /**
     * The {@code interfaces} property.
     *
     * @return the value, never null
     */
    public List<Interface> interfaces() {
        return Utils.required(interfaces, "interfaces");
    }

    /**
     * Everything wrong in the files.
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * Every item of the Spec with the file it is written in: what lets a reader group the items by
     * capability (a capability's <code>spec_path</code> and <code>technical_path</code> are those
     * files).
     *
     * @return the value, never null
     */
    public List<ItemRecord> items() {
        return Utils.required(items, "items");
    }

    /**
     * Where each item comes from: the versions that added and changed it, and since which release.
     *
     * @return the value, never null
     */
    public List<ItemOrigin> origins() {
        return Utils.required(origins, "origins");
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public List<PartView> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public List<Resource> resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public Spec spec() {
        return Utils.required(spec, "spec");
    }

    /**
     * The {@code spec_hash} property.
     *
     * @return the value, never null
     */
    public String specHash() {
        return Utils.required(specHash, "spec_hash");
    }

    /**
     * The Spec version of <code>main</code> at that commit; absent for the head of a Change's
     * branch.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> version() {
        return version.asOptional();
    }

    /**
     * The Spec versions the product records, oldest first: the ones a reader may open.
     *
     * @return the value, never null
     */
    public List<Integer> versions() {
        return Utils.required(versions, "versions");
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
        SpecView that = (SpecView) o;
        return Objects.equals(capabilities, that.capabilities)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(drift, that.drift)
                && Objects.equals(edges, that.edges)
                && Objects.equals(examples, that.examples)
                && Objects.equals(files, that.files)
                && Objects.equals(interfaces, that.interfaces)
                && Objects.equals(issues, that.issues)
                && Objects.equals(items, that.items)
                && Objects.equals(origins, that.origins)
                && Objects.equals(parts, that.parts)
                && Objects.equals(resources, that.resources)
                && Objects.equals(spec, that.spec)
                && Objects.equals(specHash, that.specHash)
                && Objects.equals(version, that.version)
                && Objects.equals(versions, that.versions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capabilities,
                commitSha,
                drift,
                edges,
                examples,
                files,
                interfaces,
                issues,
                items,
                origins,
                parts,
                resources,
                spec,
                specHash,
                version,
                versions,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SpecView{"
                + "capabilities="
                + capabilities
                + ", commitSha="
                + commitSha
                + ", drift="
                + drift
                + ", edges="
                + edges
                + ", examples="
                + examples
                + ", files="
                + files
                + ", interfaces="
                + interfaces
                + ", issues="
                + issues
                + ", items="
                + items
                + ", origins="
                + origins
                + ", parts="
                + parts
                + ", resources="
                + resources
                + ", spec="
                + spec
                + ", specHash="
                + specHash
                + ", version="
                + version
                + ", versions="
                + versions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpecView}. */
    public static final class Builder {
        private List<CapabilityView> capabilities;
        private String commitSha;
        private List<String> drift;
        private List<Edge> edges;
        private List<ExampleState> examples;
        private List<SpecFile> files;
        private List<Interface> interfaces;
        private List<String> issues;
        private List<ItemRecord> items;
        private List<ItemOrigin> origins;
        private List<PartView> parts;
        private List<Resource> resources;
        private Spec spec;
        private String specHash;
        private JsonField<Integer> version = JsonField.missing();
        private List<Integer> versions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code capabilities} property.
         *
         * @param capabilities the value
         * @return this builder
         */
        public Builder capabilities(List<CapabilityView> capabilities) {
            this.capabilities = Utils.mutableList(capabilities);
            return this;
        }

        /**
         * Adds an item to {@code capabilities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCapabilitiesItem(CapabilityView item) {
            if (this.capabilities == null) {
                this.capabilities = new ArrayList<>();
            }
            this.capabilities.add(item);
            return this;
        }

        /**
         * The commit the Spec was read at.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

        /**
         * Where the Parts <code>yggdrasil.yaml</code> builds and the Parts <code>nodes.yaml</code>
         * declares differ, one line each (<code>parts_drift</code>). Shown beside the Spec; it
         * never blocks a Change.
         *
         * @param drift the value
         * @return this builder
         */
        public Builder drift(List<String> drift) {
            this.drift = Utils.mutableList(drift);
            return this;
        }

        /**
         * Adds an item to {@code drift}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDriftItem(String item) {
            if (this.drift == null) {
                this.drift = new ArrayList<>();
            }
            this.drift.add(item);
            return this;
        }

        /**
         * The {@code edges} property.
         *
         * @param edges the value
         * @return this builder
         */
        public Builder edges(List<Edge> edges) {
            this.edges = Utils.mutableList(edges);
            return this;
        }

        /**
         * Adds an item to {@code edges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEdgesItem(Edge item) {
            if (this.edges == null) {
                this.edges = new ArrayList<>();
            }
            this.edges.add(item);
            return this;
        }

        /**
         * What the runs of Preview say about each Example: only a run the console made makes one
         * Checked.
         *
         * @param examples the value
         * @return this builder
         */
        public Builder examples(List<ExampleState> examples) {
            this.examples = Utils.mutableList(examples);
            return this;
        }

        /**
         * Adds an item to {@code examples}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExamplesItem(ExampleState item) {
            if (this.examples == null) {
                this.examples = new ArrayList<>();
            }
            this.examples.add(item);
            return this;
        }

        /**
         * The {@code files} property.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<SpecFile> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(SpecFile item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
            return this;
        }

        /**
         * The {@code interfaces} property.
         *
         * @param interfaces the value
         * @return this builder
         */
        public Builder interfaces(List<Interface> interfaces) {
            this.interfaces = Utils.mutableList(interfaces);
            return this;
        }

        /**
         * Adds an item to {@code interfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInterfacesItem(Interface item) {
            if (this.interfaces == null) {
                this.interfaces = new ArrayList<>();
            }
            this.interfaces.add(item);
            return this;
        }

        /**
         * Everything wrong in the files.
         *
         * @param issues the value
         * @return this builder
         */
        public Builder issues(List<String> issues) {
            this.issues = Utils.mutableList(issues);
            return this;
        }

        /**
         * Adds an item to {@code issues}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIssuesItem(String item) {
            if (this.issues == null) {
                this.issues = new ArrayList<>();
            }
            this.issues.add(item);
            return this;
        }

        /**
         * Every item of the Spec with the file it is written in: what lets a reader group the items
         * by capability (a capability's <code>spec_path</code> and <code>technical_path</code> are
         * those files).
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<ItemRecord> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(ItemRecord item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * Where each item comes from: the versions that added and changed it, and since which
         * release.
         *
         * @param origins the value
         * @return this builder
         */
        public Builder origins(List<ItemOrigin> origins) {
            this.origins = Utils.mutableList(origins);
            return this;
        }

        /**
         * Adds an item to {@code origins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOriginsItem(ItemOrigin item) {
            if (this.origins == null) {
                this.origins = new ArrayList<>();
            }
            this.origins.add(item);
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<PartView> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(PartView item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<Resource> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(Resource item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(Spec spec) {
            this.spec = spec;
            return this;
        }

        /**
         * The {@code spec_hash} property.
         *
         * @param specHash the value
         * @return this builder
         */
        public Builder specHash(String specHash) {
            this.specHash = specHash;
            return this;
        }

        /**
         * The Spec version of <code>main</code> at that commit; absent for the head of a Change's
         * branch.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = JsonField.ofNullable(version);
            return this;
        }

        /**
         * The Spec versions the product records, oldest first: the ones a reader may open.
         *
         * @param versions the value
         * @return this builder
         */
        public Builder versions(List<Integer> versions) {
            this.versions = Utils.mutableList(versions);
            return this;
        }

        /**
         * Adds an item to {@code versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVersionsItem(Integer item) {
            if (this.versions == null) {
                this.versions = new ArrayList<>();
            }
            this.versions.add(item);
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
         * The {@code SpecView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpecView build() {
            Utils.checkRequired(capabilities, "capabilities");
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(drift, "drift");
            Utils.checkRequired(edges, "edges");
            Utils.checkRequired(examples, "examples");
            Utils.checkRequired(files, "files");
            Utils.checkRequired(interfaces, "interfaces");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(origins, "origins");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(spec, "spec");
            Utils.checkRequired(specHash, "spec_hash");
            Utils.checkRequired(versions, "versions");
            return new SpecView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpecView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SpecView fromJson(String json) {
        return Utils.parse(json, SpecView.class);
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
