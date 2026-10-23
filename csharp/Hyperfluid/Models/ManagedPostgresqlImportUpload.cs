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
/// How the browser uploads the file.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(ManagedPostgresqlImportUploadConverter))]
public abstract partial record ManagedPostgresqlImportUpload
{
    private ManagedPostgresqlImportUpload() { }

    /// <summary>The <c>upload_type</c> tag of this variant.</summary>
    public abstract string UploadType { get; }

    /// <summary>The <c>simple</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Simple(ManagedPostgresqlImportUploadSimpleVariant Value) : ManagedPostgresqlImportUpload
    {
        /// <inheritdoc/>
        public override string UploadType => "simple";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Simple"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ManagedPostgresqlImportUpload(ManagedPostgresqlImportUploadSimpleVariant value) =>
        new Simple(value);

    /// <summary>The <c>multipart</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Multipart(ManagedPostgresqlImportUploadMultipartVariant Value) : ManagedPostgresqlImportUpload
    {
        /// <inheritdoc/>
        public override string UploadType => "multipart";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Multipart"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator ManagedPostgresqlImportUpload(
        ManagedPostgresqlImportUploadMultipartVariant value
    ) => new Multipart(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>upload_type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : ManagedPostgresqlImportUpload
    {
        /// <inheritdoc/>
        public override string UploadType => Tag;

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

internal sealed class ManagedPostgresqlImportUploadConverter : JsonConverter<ManagedPostgresqlImportUpload>
{
    public override ManagedPostgresqlImportUpload Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "upload_type") switch
        {
            "simple" => new ManagedPostgresqlImportUpload.Simple(
                Json.Deserialize<ManagedPostgresqlImportUploadSimpleVariant>(root, options)
            ),
            "multipart" => new ManagedPostgresqlImportUpload.Multipart(
                Json.Deserialize<ManagedPostgresqlImportUploadMultipartVariant>(root, options)
            ),
            var tag => new ManagedPostgresqlImportUpload.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(
        Utf8JsonWriter writer,
        ManagedPostgresqlImportUpload value,
        JsonSerializerOptions options
    )
    {
        if (value is ManagedPostgresqlImportUpload.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case ManagedPostgresqlImportUpload.Simple variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case ManagedPostgresqlImportUpload.Multipart variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "upload_type", value.UploadType, fields, options);
    }
}
