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
/// FileSorter source configuration (S3 bucket for unsorted files).
/// </summary>
/// <remarks>
/// <para>
/// Two variants are accepted:
/// </para>
/// <para>
/// * **<c>DataContainer</c>** (legacy) — a <c>DataContainerBucket</c> UUID from Postgres.
///   The DataDock that owns the container is resolved automatically, and the
///   shared-RGW path is attempted first with a fallback to the legacy per-DataDock
///   Vault credentials.
/// </para>
/// <para>
/// * **<c>HarborBucket</c>** (ADR-0008) — an <c>HFBucket</c> CRD name under a Harbor UUID.
///   The bucket must exist and be Ready in the cluster. **No legacy fallback** —
///   if the Harbor has no <c>HarborStorageBinding</c> pointing at a Ready <c>OrgStorage</c>,
///   the request fails immediately with a clear error.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(FileSorterSourceConfigConverter))]
public abstract partial record FileSorterSourceConfig
{
    private FileSorterSourceConfig() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>data_container</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DataContainer(FileSorterSourceConfigDataContainerVariant Value) : FileSorterSourceConfig
    {
        /// <inheritdoc/>
        public override string Type => "data_container";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DataContainer"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileSorterSourceConfig(FileSorterSourceConfigDataContainerVariant value) =>
        new DataContainer(value);

    /// <summary>The <c>harbor_bucket</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HarborBucket(FileSorterSourceConfigHarborBucketVariant Value) : FileSorterSourceConfig
    {
        /// <inheritdoc/>
        public override string Type => "harbor_bucket";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HarborBucket"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileSorterSourceConfig(FileSorterSourceConfigHarborBucketVariant value) =>
        new HarborBucket(value);

    /// <summary>The <c>external_s3</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ExternalS3(FileSorterSourceConfigExternalS3Variant Value) : FileSorterSourceConfig
    {
        /// <inheritdoc/>
        public override string Type => "external_s3";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ExternalS3"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator FileSorterSourceConfig(FileSorterSourceConfigExternalS3Variant value) =>
        new ExternalS3(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : FileSorterSourceConfig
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

internal sealed class FileSorterSourceConfigConverter : JsonConverter<FileSorterSourceConfig>
{
    public override FileSorterSourceConfig Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "data_container" => new FileSorterSourceConfig.DataContainer(
                Json.Deserialize<FileSorterSourceConfigDataContainerVariant>(root, options)
            ),
            "harbor_bucket" => new FileSorterSourceConfig.HarborBucket(
                Json.Deserialize<FileSorterSourceConfigHarborBucketVariant>(root, options)
            ),
            "external_s3" => new FileSorterSourceConfig.ExternalS3(
                Json.Deserialize<FileSorterSourceConfigExternalS3Variant>(root, options)
            ),
            var tag => new FileSorterSourceConfig.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, FileSorterSourceConfig value, JsonSerializerOptions options)
    {
        if (value is FileSorterSourceConfig.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case FileSorterSourceConfig.DataContainer variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case FileSorterSourceConfig.HarborBucket variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case FileSorterSourceConfig.ExternalS3 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
