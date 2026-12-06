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
/// S3 source configuration for S3-to-S3 copy.
/// </summary>
/// <remarks>
/// <para>
/// Two variants are accepted:
/// </para>
/// <para>
/// * **<c>DataContainer</c>** (legacy) — a <c>DataContainerBucket</c> UUID from Postgres.
///   Behaves identically to <c>FileSorterSourceConfig::DataContainer</c>.
/// </para>
/// <para>
/// * **<c>HarborBucket</c>** (ADR-0008) — an <c>HFBucket</c> CRD name under a Harbor UUID.
///   The bucket must exist and be Ready. No legacy fallback.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(CopyS3SourceConfigConverter))]
public abstract partial record CopyS3SourceConfig
{
    private CopyS3SourceConfig() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>data_container</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record DataContainer(CopyS3SourceConfigDataContainerVariant Value) : CopyS3SourceConfig
    {
        /// <inheritdoc/>
        public override string Type => "data_container";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="DataContainer"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CopyS3SourceConfig(CopyS3SourceConfigDataContainerVariant value) =>
        new DataContainer(value);

    /// <summary>The <c>harbor_bucket</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record HarborBucket(CopyS3SourceConfigHarborBucketVariant Value) : CopyS3SourceConfig
    {
        /// <inheritdoc/>
        public override string Type => "harbor_bucket";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="HarborBucket"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CopyS3SourceConfig(CopyS3SourceConfigHarborBucketVariant value) =>
        new HarborBucket(value);

    /// <summary>The <c>external_s3</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record ExternalS3(CopyS3SourceConfigExternalS3Variant Value) : CopyS3SourceConfig
    {
        /// <inheritdoc/>
        public override string Type => "external_s3";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="ExternalS3"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CopyS3SourceConfig(CopyS3SourceConfigExternalS3Variant value) =>
        new ExternalS3(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : CopyS3SourceConfig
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

internal sealed class CopyS3SourceConfigConverter : JsonConverter<CopyS3SourceConfig>
{
    public override CopyS3SourceConfig Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "data_container" => new CopyS3SourceConfig.DataContainer(
                Json.Deserialize<CopyS3SourceConfigDataContainerVariant>(root, options)
            ),
            "harbor_bucket" => new CopyS3SourceConfig.HarborBucket(
                Json.Deserialize<CopyS3SourceConfigHarborBucketVariant>(root, options)
            ),
            "external_s3" => new CopyS3SourceConfig.ExternalS3(
                Json.Deserialize<CopyS3SourceConfigExternalS3Variant>(root, options)
            ),
            var tag => new CopyS3SourceConfig.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, CopyS3SourceConfig value, JsonSerializerOptions options)
    {
        if (value is CopyS3SourceConfig.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case CopyS3SourceConfig.DataContainer variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CopyS3SourceConfig.HarborBucket variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CopyS3SourceConfig.ExternalS3 variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
