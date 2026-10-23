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
/// The Hyperfluid resource a detail field's value refers to, so the console can
/// link to it instead of printing a dead string.
/// </summary>
/// <remarks>
/// <para>
/// Resolved on this side rather than by sniffing the rendered value: the console
/// would otherwise have to re-derive from a display string (<c>s3://bucket/prefix</c>,
/// <c>catalog.schema.table</c>) what is known exactly here, and would follow the
/// wrong link the first time a rendering changed.
/// </para>
/// <para>
/// Every variant carries what the console's route needs, already resolved — a
/// table names its data container by id, because that is what the catalog page
/// is addressed by, even though the executor spec only ever names its catalog.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(PipelineFieldReferenceConverter))]
public abstract partial record PipelineFieldReference
{
    private PipelineFieldReference() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>bucket</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Bucket(PipelineFieldReferenceBucketVariant Value) : PipelineFieldReference
    {
        /// <inheritdoc/>
        public override string Kind => "bucket";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Bucket"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator PipelineFieldReference(PipelineFieldReferenceBucketVariant value) =>
        new Bucket(value);

    /// <summary>The <c>shared_model</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record SharedModel(PipelineFieldReferenceSharedModelVariant Value) : PipelineFieldReference
    {
        /// <inheritdoc/>
        public override string Kind => "shared_model";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="SharedModel"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator PipelineFieldReference(PipelineFieldReferenceSharedModelVariant value) =>
        new SharedModel(value);

    /// <summary>The <c>table</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Table(PipelineFieldReferenceTableVariant Value) : PipelineFieldReference
    {
        /// <inheritdoc/>
        public override string Kind => "table";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Table"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator PipelineFieldReference(PipelineFieldReferenceTableVariant value) =>
        new Table(value);

    /// <summary>The <c>credential</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Credential(PipelineFieldReferenceCredentialVariant Value) : PipelineFieldReference
    {
        /// <inheritdoc/>
        public override string Kind => "credential";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Credential"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator PipelineFieldReference(PipelineFieldReferenceCredentialVariant value) =>
        new Credential(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : PipelineFieldReference
    {
        /// <inheritdoc/>
        public override string Kind => Tag;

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

internal sealed class PipelineFieldReferenceConverter : JsonConverter<PipelineFieldReference>
{
    public override PipelineFieldReference Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "bucket" => new PipelineFieldReference.Bucket(
                Json.Deserialize<PipelineFieldReferenceBucketVariant>(root, options)
            ),
            "shared_model" => new PipelineFieldReference.SharedModel(
                Json.Deserialize<PipelineFieldReferenceSharedModelVariant>(root, options)
            ),
            "table" => new PipelineFieldReference.Table(
                Json.Deserialize<PipelineFieldReferenceTableVariant>(root, options)
            ),
            "credential" => new PipelineFieldReference.Credential(
                Json.Deserialize<PipelineFieldReferenceCredentialVariant>(root, options)
            ),
            var tag => new PipelineFieldReference.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, PipelineFieldReference value, JsonSerializerOptions options)
    {
        if (value is PipelineFieldReference.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case PipelineFieldReference.Bucket variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case PipelineFieldReference.SharedModel variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case PipelineFieldReference.Table variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case PipelineFieldReference.Credential variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
