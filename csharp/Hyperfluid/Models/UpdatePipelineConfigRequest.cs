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
/// Discriminated union for pipeline *config update* requests: one variant per
/// pipeline shape, plus <c>schedule</c> for the edit every pipeline accepts.
/// </summary>
/// <remarks>
/// <para>
/// A body states the settings the pipeline should end up with, not a patch.
/// The exceptions are credentials (left blank, a stored one is kept) and
/// <c>schedule</c> (omitted, the current one is kept). Name and environment never
/// change, nor does the one-off/recurring kind of the schedule.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(UpdatePipelineConfigRequestConverter))]
public abstract partial record UpdatePipelineConfigRequest
{
    private UpdatePipelineConfigRequest() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>share_point</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SharePoint(UpdatePipelineConfigRequestSharePointVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "share_point";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SharePoint"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestSharePointVariant value) =>
        new SharePoint(value);

    /// <summary>The <c>g_drive</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record GDrive(UpdatePipelineConfigRequestGDriveVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "g_drive";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="GDrive"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestGDriveVariant value) =>
        new GDrive(value);

    /// <summary>The <c>trino</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Trino(UpdatePipelineConfigRequestTrinoVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "trino";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Trino"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestTrinoVariant value) =>
        new Trino(value);

    /// <summary>The <c>file_sorter</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record FileSorter(UpdatePipelineConfigRequestFileSorterVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "file_sorter";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="FileSorter"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestFileSorterVariant value) =>
        new FileSorter(value);

    /// <summary>The <c>s3_copy</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record S3Copy(UpdatePipelineConfigRequestS3CopyVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "s3_copy";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="S3Copy"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestS3CopyVariant value) =>
        new S3Copy(value);

    /// <summary>The <c>page_splitter</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record PageSplitter(UpdatePipelineConfigRequestPageSplitterVariant Value)
        : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "page_splitter";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="PageSplitter"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestPageSplitterVariant value) =>
        new PageSplitter(value);

    /// <summary>The <c>context_enricher</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ContextEnricher(UpdatePipelineConfigRequestContextEnricherVariant Value)
        : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "context_enricher";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ContextEnricher"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(
        UpdatePipelineConfigRequestContextEnricherVariant value
    ) => new ContextEnricher(value);

    /// <summary>The <c>decision_scan</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DecisionScan(UpdatePipelineConfigRequestDecisionScanVariant Value)
        : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "decision_scan";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DecisionScan"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestDecisionScanVariant value) =>
        new DecisionScan(value);

    /// <summary>The <c>inbound_email</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record InboundEmail(UpdatePipelineConfigRequestInboundEmailVariant Value)
        : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "inbound_email";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="InboundEmail"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestInboundEmailVariant value) =>
        new InboundEmail(value);

    /// <summary>The <c>open_data</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record OpenData(UpdatePipelineConfigRequestOpenDataVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "open_data";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="OpenData"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestOpenDataVariant value) =>
        new OpenData(value);

    /// <summary>The <c>connector_ingest</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ConnectorIngest(UpdatePipelineConfigRequestConnectorIngestVariant Value)
        : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "connector_ingest";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ConnectorIngest"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(
        UpdatePipelineConfigRequestConnectorIngestVariant value
    ) => new ConnectorIngest(value);

    /// <summary>The <c>schedule</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Schedule(UpdatePipelineConfigRequestScheduleVariant Value) : UpdatePipelineConfigRequest
    {
        /// <inheritdoc/>
        public override string Type => "schedule";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Schedule"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator UpdatePipelineConfigRequest(UpdatePipelineConfigRequestScheduleVariant value) =>
        new Schedule(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : UpdatePipelineConfigRequest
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

internal sealed class UpdatePipelineConfigRequestConverter : JsonConverter<UpdatePipelineConfigRequest>
{
    public override UpdatePipelineConfigRequest Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "share_point" => new UpdatePipelineConfigRequest.SharePoint(
                Json.Deserialize<UpdatePipelineConfigRequestSharePointVariant>(root, options)
            ),
            "g_drive" => new UpdatePipelineConfigRequest.GDrive(
                Json.Deserialize<UpdatePipelineConfigRequestGDriveVariant>(root, options)
            ),
            "trino" => new UpdatePipelineConfigRequest.Trino(
                Json.Deserialize<UpdatePipelineConfigRequestTrinoVariant>(root, options)
            ),
            "file_sorter" => new UpdatePipelineConfigRequest.FileSorter(
                Json.Deserialize<UpdatePipelineConfigRequestFileSorterVariant>(root, options)
            ),
            "s3_copy" => new UpdatePipelineConfigRequest.S3Copy(
                Json.Deserialize<UpdatePipelineConfigRequestS3CopyVariant>(root, options)
            ),
            "page_splitter" => new UpdatePipelineConfigRequest.PageSplitter(
                Json.Deserialize<UpdatePipelineConfigRequestPageSplitterVariant>(root, options)
            ),
            "context_enricher" => new UpdatePipelineConfigRequest.ContextEnricher(
                Json.Deserialize<UpdatePipelineConfigRequestContextEnricherVariant>(root, options)
            ),
            "decision_scan" => new UpdatePipelineConfigRequest.DecisionScan(
                Json.Deserialize<UpdatePipelineConfigRequestDecisionScanVariant>(root, options)
            ),
            "inbound_email" => new UpdatePipelineConfigRequest.InboundEmail(
                Json.Deserialize<UpdatePipelineConfigRequestInboundEmailVariant>(root, options)
            ),
            "open_data" => new UpdatePipelineConfigRequest.OpenData(
                Json.Deserialize<UpdatePipelineConfigRequestOpenDataVariant>(root, options)
            ),
            "connector_ingest" => new UpdatePipelineConfigRequest.ConnectorIngest(
                Json.Deserialize<UpdatePipelineConfigRequestConnectorIngestVariant>(root, options)
            ),
            "schedule" => new UpdatePipelineConfigRequest.Schedule(
                Json.Deserialize<UpdatePipelineConfigRequestScheduleVariant>(root, options)
            ),
            var tag => new UpdatePipelineConfigRequest.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, UpdatePipelineConfigRequest value, JsonSerializerOptions options)
    {
        if (value is UpdatePipelineConfigRequest.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case UpdatePipelineConfigRequest.SharePoint variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.GDrive variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.Trino variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.FileSorter variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.S3Copy variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.PageSplitter variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.ContextEnricher variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.DecisionScan variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.InboundEmail variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.OpenData variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.ConnectorIngest variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case UpdatePipelineConfigRequest.Schedule variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
