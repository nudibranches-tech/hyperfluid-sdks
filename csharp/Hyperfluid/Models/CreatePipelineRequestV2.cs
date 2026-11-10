// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Discriminated union for pipeline creation requests
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(CreatePipelineRequestV2Converter))]
public abstract partial record CreatePipelineRequestV2
{
    private CreatePipelineRequestV2() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>file_sorter</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record FileSorter(CreatePipelineRequestV2FileSorterVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "file_sorter";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="FileSorter"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2FileSorterVariant value) =>
        new FileSorter(value);

    /// <summary>The <c>trino</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Trino(CreatePipelineRequestV2TrinoVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "trino";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Trino"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2TrinoVariant value) =>
        new Trino(value);

    /// <summary>The <c>file_router</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record FileRouter(CreatePipelineRequestV2FileRouterVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "file_router";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="FileRouter"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2FileRouterVariant value) =>
        new FileRouter(value);

    /// <summary>The <c>copy</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Copy(CreatePipelineRequestV2CopyVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "copy";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Copy"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2CopyVariant value) =>
        new Copy(value);

    /// <summary>The <c>s3_copy</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3Copy(CreatePipelineRequestV2s3CopyVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "s3_copy";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3Copy"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2s3CopyVariant value) =>
        new S3Copy(value);

    /// <summary>The <c>page_splitter</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PageSplitter(CreatePipelineRequestV2PageSplitterVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "page_splitter";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PageSplitter"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2PageSplitterVariant value) =>
        new PageSplitter(value);

    /// <summary>The <c>context_enricher</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ContextEnricher(CreatePipelineRequestV2ContextEnricherVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "context_enricher";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ContextEnricher"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2ContextEnricherVariant value) =>
        new ContextEnricher(value);

    /// <summary>The <c>g_drive</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record GDrive(CreatePipelineRequestV2gDriveVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "g_drive";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="GDrive"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2gDriveVariant value) =>
        new GDrive(value);

    /// <summary>The <c>inbound_email</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record InboundEmail(CreatePipelineRequestV2InboundEmailVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "inbound_email";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="InboundEmail"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2InboundEmailVariant value) =>
        new InboundEmail(value);

    /// <summary>The <c>open_data</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record OpenData(CreatePipelineRequestV2OpenDataVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "open_data";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="OpenData"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2OpenDataVariant value) =>
        new OpenData(value);

    /// <summary>The <c>share_point</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SharePoint(CreatePipelineRequestV2SharePointVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "share_point";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SharePoint"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2SharePointVariant value) =>
        new SharePoint(value);

    /// <summary>The <c>decision_scan</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DecisionScan(CreatePipelineRequestV2DecisionScanVariant Value) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => "decision_scan";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DecisionScan"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CreatePipelineRequestV2(CreatePipelineRequestV2DecisionScanVariant value) =>
        new DecisionScan(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : CreatePipelineRequestV2
    {
        /// <inheritdoc/>
        public override string Type => Tag;

        /// <inheritdoc/>
        public bool Equals(Unrecognized? other) =>
            other is not null
            && base.Equals(other)
            && Tag == other.Tag
            && global::Hyperfluid.Equality.Equal(Raw, other.Raw);

        /// <inheritdoc/>
        public override int GetHashCode() => HashCode.Combine(base.GetHashCode(), Tag);
    }
}

internal sealed class CreatePipelineRequestV2Converter : JsonConverter<CreatePipelineRequestV2>
{
    public override CreatePipelineRequestV2 Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "file_sorter" => new CreatePipelineRequestV2.FileSorter(
                Json.Deserialize<CreatePipelineRequestV2FileSorterVariant>(root, options)
            ),
            "trino" => new CreatePipelineRequestV2.Trino(
                Json.Deserialize<CreatePipelineRequestV2TrinoVariant>(root, options)
            ),
            "file_router" => new CreatePipelineRequestV2.FileRouter(
                Json.Deserialize<CreatePipelineRequestV2FileRouterVariant>(root, options)
            ),
            "copy" => new CreatePipelineRequestV2.Copy(
                Json.Deserialize<CreatePipelineRequestV2CopyVariant>(root, options)
            ),
            "s3_copy" => new CreatePipelineRequestV2.S3Copy(
                Json.Deserialize<CreatePipelineRequestV2s3CopyVariant>(root, options)
            ),
            "page_splitter" => new CreatePipelineRequestV2.PageSplitter(
                Json.Deserialize<CreatePipelineRequestV2PageSplitterVariant>(root, options)
            ),
            "context_enricher" => new CreatePipelineRequestV2.ContextEnricher(
                Json.Deserialize<CreatePipelineRequestV2ContextEnricherVariant>(root, options)
            ),
            "g_drive" => new CreatePipelineRequestV2.GDrive(
                Json.Deserialize<CreatePipelineRequestV2gDriveVariant>(root, options)
            ),
            "inbound_email" => new CreatePipelineRequestV2.InboundEmail(
                Json.Deserialize<CreatePipelineRequestV2InboundEmailVariant>(root, options)
            ),
            "open_data" => new CreatePipelineRequestV2.OpenData(
                Json.Deserialize<CreatePipelineRequestV2OpenDataVariant>(root, options)
            ),
            "share_point" => new CreatePipelineRequestV2.SharePoint(
                Json.Deserialize<CreatePipelineRequestV2SharePointVariant>(root, options)
            ),
            "decision_scan" => new CreatePipelineRequestV2.DecisionScan(
                Json.Deserialize<CreatePipelineRequestV2DecisionScanVariant>(root, options)
            ),
            var tag => new CreatePipelineRequestV2.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, CreatePipelineRequestV2 value, JsonSerializerOptions options)
    {
        if (value is CreatePipelineRequestV2.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case CreatePipelineRequestV2.FileSorter variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.Trino variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.FileRouter variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.Copy variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.S3Copy variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.PageSplitter variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.ContextEnricher variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.GDrive variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.InboundEmail variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.OpenData variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.SharePoint variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CreatePipelineRequestV2.DecisionScan variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
