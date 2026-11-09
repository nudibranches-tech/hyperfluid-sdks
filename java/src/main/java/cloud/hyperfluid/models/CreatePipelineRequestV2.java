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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Discriminated union for pipeline creation requests
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = CreatePipelineRequestV2.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.FileSorter.class, name = "file_sorter"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.Trino.class, name = "trino"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.FileRouter.class, name = "file_router"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.Copy.class, name = "copy"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.S3Copy.class, name = "s3_copy"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.PageSplitter.class, name = "page_splitter"),
    @JsonSubTypes.Type(
            value = CreatePipelineRequestV2.ContextEnricher.class,
            name = "context_enricher"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.GDrive.class, name = "g_drive"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.InboundEmail.class, name = "inbound_email"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.OpenData.class, name = "open_data"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.SharePoint.class, name = "share_point"),
    @JsonSubTypes.Type(value = CreatePipelineRequestV2.DecisionScan.class, name = "decision_scan")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class CreatePipelineRequestV2 {

    private CreatePipelineRequestV2() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code file_sorter} variant.
     *
     * @return whether it is
     */
    public final boolean isFileSorter() {
        return this instanceof FileSorter;
    }

    /**
     * This value as the {@code file_sorter} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final FileSorter asFileSorter() {
        if (this instanceof FileSorter) {
            return (FileSorter) this;
        }
        throw new IllegalStateException("not the file_sorter variant: " + type());
    }

    /**
     * Whether this is the {@code trino} variant.
     *
     * @return whether it is
     */
    public final boolean isTrino() {
        return this instanceof Trino;
    }

    /**
     * This value as the {@code trino} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Trino asTrino() {
        if (this instanceof Trino) {
            return (Trino) this;
        }
        throw new IllegalStateException("not the trino variant: " + type());
    }

    /**
     * Whether this is the {@code file_router} variant.
     *
     * @return whether it is
     */
    public final boolean isFileRouter() {
        return this instanceof FileRouter;
    }

    /**
     * This value as the {@code file_router} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final FileRouter asFileRouter() {
        if (this instanceof FileRouter) {
            return (FileRouter) this;
        }
        throw new IllegalStateException("not the file_router variant: " + type());
    }

    /**
     * Whether this is the {@code copy} variant.
     *
     * @return whether it is
     */
    public final boolean isCopy() {
        return this instanceof Copy;
    }

    /**
     * This value as the {@code copy} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Copy asCopy() {
        if (this instanceof Copy) {
            return (Copy) this;
        }
        throw new IllegalStateException("not the copy variant: " + type());
    }

    /**
     * Whether this is the {@code s3_copy} variant.
     *
     * @return whether it is
     */
    public final boolean isS3Copy() {
        return this instanceof S3Copy;
    }

    /**
     * This value as the {@code s3_copy} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final S3Copy asS3Copy() {
        if (this instanceof S3Copy) {
            return (S3Copy) this;
        }
        throw new IllegalStateException("not the s3_copy variant: " + type());
    }

    /**
     * Whether this is the {@code page_splitter} variant.
     *
     * @return whether it is
     */
    public final boolean isPageSplitter() {
        return this instanceof PageSplitter;
    }

    /**
     * This value as the {@code page_splitter} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PageSplitter asPageSplitter() {
        if (this instanceof PageSplitter) {
            return (PageSplitter) this;
        }
        throw new IllegalStateException("not the page_splitter variant: " + type());
    }

    /**
     * Whether this is the {@code context_enricher} variant.
     *
     * @return whether it is
     */
    public final boolean isContextEnricher() {
        return this instanceof ContextEnricher;
    }

    /**
     * This value as the {@code context_enricher} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ContextEnricher asContextEnricher() {
        if (this instanceof ContextEnricher) {
            return (ContextEnricher) this;
        }
        throw new IllegalStateException("not the context_enricher variant: " + type());
    }

    /**
     * Whether this is the {@code g_drive} variant.
     *
     * @return whether it is
     */
    public final boolean isGDrive() {
        return this instanceof GDrive;
    }

    /**
     * This value as the {@code g_drive} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final GDrive asGDrive() {
        if (this instanceof GDrive) {
            return (GDrive) this;
        }
        throw new IllegalStateException("not the g_drive variant: " + type());
    }

    /**
     * Whether this is the {@code inbound_email} variant.
     *
     * @return whether it is
     */
    public final boolean isInboundEmail() {
        return this instanceof InboundEmail;
    }

    /**
     * This value as the {@code inbound_email} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InboundEmail asInboundEmail() {
        if (this instanceof InboundEmail) {
            return (InboundEmail) this;
        }
        throw new IllegalStateException("not the inbound_email variant: " + type());
    }

    /**
     * Whether this is the {@code open_data} variant.
     *
     * @return whether it is
     */
    public final boolean isOpenData() {
        return this instanceof OpenData;
    }

    /**
     * This value as the {@code open_data} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final OpenData asOpenData() {
        if (this instanceof OpenData) {
            return (OpenData) this;
        }
        throw new IllegalStateException("not the open_data variant: " + type());
    }

    /**
     * Whether this is the {@code share_point} variant.
     *
     * @return whether it is
     */
    public final boolean isSharePoint() {
        return this instanceof SharePoint;
    }

    /**
     * This value as the {@code share_point} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SharePoint asSharePoint() {
        if (this instanceof SharePoint) {
            return (SharePoint) this;
        }
        throw new IllegalStateException("not the share_point variant: " + type());
    }

    /**
     * Whether this is the {@code decision_scan} variant.
     *
     * @return whether it is
     */
    public final boolean isDecisionScan() {
        return this instanceof DecisionScan;
    }

    /**
     * This value as the {@code decision_scan} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final DecisionScan asDecisionScan() {
        if (this instanceof DecisionScan) {
            return (DecisionScan) this;
        }
        throw new IllegalStateException("not the decision_scan variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code file_sorter} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFileSorter(CreatePipelineRequestV2FileSorterVariant value);

        /**
         * Visits the {@code trino} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitTrino(CreatePipelineRequestV2TrinoVariant value);

        /**
         * Visits the {@code file_router} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFileRouter(CreatePipelineRequestV2FileRouterVariant value);

        /**
         * Visits the {@code copy} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCopy(CreatePipelineRequestV2CopyVariant value);

        /**
         * Visits the {@code s3_copy} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitS3Copy(CreatePipelineRequestV2s3CopyVariant value);

        /**
         * Visits the {@code page_splitter} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPageSplitter(CreatePipelineRequestV2PageSplitterVariant value);

        /**
         * Visits the {@code context_enricher} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitContextEnricher(CreatePipelineRequestV2ContextEnricherVariant value);

        /**
         * Visits the {@code g_drive} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitGDrive(CreatePipelineRequestV2gDriveVariant value);

        /**
         * Visits the {@code inbound_email} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInboundEmail(CreatePipelineRequestV2InboundEmailVariant value);

        /**
         * Visits the {@code open_data} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOpenData(CreatePipelineRequestV2OpenDataVariant value);

        /**
         * Visits the {@code share_point} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSharePoint(CreatePipelineRequestV2SharePointVariant value);

        /**
         * Visits the {@code decision_scan} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDecisionScan(CreatePipelineRequestV2DecisionScanVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown CreatePipelineRequestV2 variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code CreatePipelineRequestV2}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreatePipelineRequestV2 fromJson(String json) {
        return Utils.parse(json, CreatePipelineRequestV2.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code file_sorter} variant. */
    @JsonTypeName("file_sorter")
    public static final class FileSorter extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2FileSorterVariant data;

        private FileSorter() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public FileSorter(CreatePipelineRequestV2FileSorterVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static FileSorter of(CreatePipelineRequestV2FileSorterVariant data) {
            return new FileSorter(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "file_sorter";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2FileSorterVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            FileSorter that = (FileSorter) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "FileSorter{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFileSorter(data);
        }
    }

    /** The {@code trino} variant. */
    @JsonTypeName("trino")
    public static final class Trino extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2TrinoVariant data;

        private Trino() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Trino(CreatePipelineRequestV2TrinoVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Trino of(CreatePipelineRequestV2TrinoVariant data) {
            return new Trino(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "trino";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2TrinoVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Trino that = (Trino) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Trino{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitTrino(data);
        }
    }

    /** The {@code file_router} variant. */
    @JsonTypeName("file_router")
    public static final class FileRouter extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2FileRouterVariant data;

        private FileRouter() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public FileRouter(CreatePipelineRequestV2FileRouterVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static FileRouter of(CreatePipelineRequestV2FileRouterVariant data) {
            return new FileRouter(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "file_router";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2FileRouterVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            FileRouter that = (FileRouter) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "FileRouter{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFileRouter(data);
        }
    }

    /** The {@code copy} variant. */
    @JsonTypeName("copy")
    public static final class Copy extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2CopyVariant data;

        private Copy() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Copy(CreatePipelineRequestV2CopyVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Copy of(CreatePipelineRequestV2CopyVariant data) {
            return new Copy(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "copy";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2CopyVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Copy that = (Copy) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Copy{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCopy(data);
        }
    }

    /** The {@code s3_copy} variant. */
    @JsonTypeName("s3_copy")
    public static final class S3Copy extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2s3CopyVariant data;

        private S3Copy() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public S3Copy(CreatePipelineRequestV2s3CopyVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static S3Copy of(CreatePipelineRequestV2s3CopyVariant data) {
            return new S3Copy(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "s3_copy";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2s3CopyVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            S3Copy that = (S3Copy) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "S3Copy{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitS3Copy(data);
        }
    }

    /** The {@code page_splitter} variant. */
    @JsonTypeName("page_splitter")
    public static final class PageSplitter extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2PageSplitterVariant data;

        private PageSplitter() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PageSplitter(CreatePipelineRequestV2PageSplitterVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PageSplitter of(CreatePipelineRequestV2PageSplitterVariant data) {
            return new PageSplitter(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "page_splitter";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2PageSplitterVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PageSplitter that = (PageSplitter) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PageSplitter{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPageSplitter(data);
        }
    }

    /** The {@code context_enricher} variant. */
    @JsonTypeName("context_enricher")
    public static final class ContextEnricher extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2ContextEnricherVariant data;

        private ContextEnricher() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ContextEnricher(CreatePipelineRequestV2ContextEnricherVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ContextEnricher of(CreatePipelineRequestV2ContextEnricherVariant data) {
            return new ContextEnricher(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "context_enricher";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2ContextEnricherVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ContextEnricher that = (ContextEnricher) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ContextEnricher{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitContextEnricher(data);
        }
    }

    /** The {@code g_drive} variant. */
    @JsonTypeName("g_drive")
    public static final class GDrive extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2gDriveVariant data;

        private GDrive() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public GDrive(CreatePipelineRequestV2gDriveVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static GDrive of(CreatePipelineRequestV2gDriveVariant data) {
            return new GDrive(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "g_drive";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2gDriveVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            GDrive that = (GDrive) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "GDrive{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitGDrive(data);
        }
    }

    /** The {@code inbound_email} variant. */
    @JsonTypeName("inbound_email")
    public static final class InboundEmail extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2InboundEmailVariant data;

        private InboundEmail() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InboundEmail(CreatePipelineRequestV2InboundEmailVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InboundEmail of(CreatePipelineRequestV2InboundEmailVariant data) {
            return new InboundEmail(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "inbound_email";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2InboundEmailVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InboundEmail that = (InboundEmail) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InboundEmail{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInboundEmail(data);
        }
    }

    /** The {@code open_data} variant. */
    @JsonTypeName("open_data")
    public static final class OpenData extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2OpenDataVariant data;

        private OpenData() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public OpenData(CreatePipelineRequestV2OpenDataVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static OpenData of(CreatePipelineRequestV2OpenDataVariant data) {
            return new OpenData(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "open_data";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2OpenDataVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            OpenData that = (OpenData) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "OpenData{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOpenData(data);
        }
    }

    /** The {@code share_point} variant. */
    @JsonTypeName("share_point")
    public static final class SharePoint extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2SharePointVariant data;

        private SharePoint() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SharePoint(CreatePipelineRequestV2SharePointVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SharePoint of(CreatePipelineRequestV2SharePointVariant data) {
            return new SharePoint(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "share_point";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2SharePointVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SharePoint that = (SharePoint) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SharePoint{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSharePoint(data);
        }
    }

    /** The {@code decision_scan} variant. */
    @JsonTypeName("decision_scan")
    public static final class DecisionScan extends CreatePipelineRequestV2 {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreatePipelineRequestV2DecisionScanVariant data;

        private DecisionScan() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public DecisionScan(CreatePipelineRequestV2DecisionScanVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static DecisionScan of(CreatePipelineRequestV2DecisionScanVariant data) {
            return new DecisionScan(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "decision_scan";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreatePipelineRequestV2DecisionScanVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            DecisionScan that = (DecisionScan) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "DecisionScan{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDecisionScan(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends CreatePipelineRequestV2 {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
