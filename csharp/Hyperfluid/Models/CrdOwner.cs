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
/// Who "owns" a CRD from the console's point of view — derived purely
/// from metadata markers, never from the CRD's spec. Useful to explain to
/// the user what will happen when they delete it.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(CrdOwnerConverter))]
public abstract partial record CrdOwner
{
    private CrdOwner() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>ui</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Ui(CrdOwnerUiVariant Value) : CrdOwner
    {
        /// <inheritdoc/>
        public override string Kind => "ui";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Ui"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CrdOwner(CrdOwnerUiVariant value) => new Ui(value);

    /// <summary>The <c>pipeline</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Pipeline(CrdOwnerPipelineVariant Value) : CrdOwner
    {
        /// <inheritdoc/>
        public override string Kind => "pipeline";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Pipeline"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CrdOwner(CrdOwnerPipelineVariant value) => new Pipeline(value);

    /// <summary>The <c>gitops</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Gitops(CrdOwnerGitopsVariant Value) : CrdOwner
    {
        /// <inheritdoc/>
        public override string Kind => "gitops";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Gitops"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CrdOwner(CrdOwnerGitopsVariant value) => new Gitops(value);

    /// <summary>The <c>unknown</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Unknown(CrdOwnerUnknownVariant Value) : CrdOwner
    {
        /// <inheritdoc/>
        public override string Kind => "unknown";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Unknown"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator CrdOwner(CrdOwnerUnknownVariant value) => new Unknown(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : CrdOwner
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

internal sealed class CrdOwnerConverter : JsonConverter<CrdOwner>
{
    public override CrdOwner Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "ui" => new CrdOwner.Ui(Json.Deserialize<CrdOwnerUiVariant>(root, options)),
            "pipeline" => new CrdOwner.Pipeline(Json.Deserialize<CrdOwnerPipelineVariant>(root, options)),
            "gitops" => new CrdOwner.Gitops(Json.Deserialize<CrdOwnerGitopsVariant>(root, options)),
            "unknown" => new CrdOwner.Unknown(Json.Deserialize<CrdOwnerUnknownVariant>(root, options)),
            var tag => new CrdOwner.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, CrdOwner value, JsonSerializerOptions options)
    {
        if (value is CrdOwner.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case CrdOwner.Ui variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CrdOwner.Pipeline variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CrdOwner.Gitops variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case CrdOwner.Unknown variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
