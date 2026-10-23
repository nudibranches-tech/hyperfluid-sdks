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
/// Which revision of the repository the file is read at.
/// </summary>
/// <remarks>
/// <para>
/// Serialized with a <c>type</c> discriminator (<c>{type: Branch, name}</c> /
/// <c>{type: Tag, pattern}</c>). Its CRD schema is written by hand: the one schemars
/// derives for a multi-variant tagged enum is a <c>oneOf</c> that kube cannot make
/// structural.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(GitRefConverter))]
public abstract partial record GitRef
{
    private GitRef() { }

    /// <summary>The <c>type</c> tag of this variant.</summary>
    public abstract string Type { get; }

    /// <summary>The <c>Branch</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Branch(GitRefBranchVariant Value) : GitRef
    {
        /// <inheritdoc/>
        public override string Type => "Branch";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Branch"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator GitRef(GitRefBranchVariant value) => new Branch(value);

    /// <summary>The <c>Tag</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record TagVariant(GitRefTagVariant Value) : GitRef
    {
        /// <inheritdoc/>
        public override string Type => "Tag";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="TagVariant"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator GitRef(GitRefTagVariant value) => new TagVariant(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>type</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : GitRef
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

internal sealed class GitRefConverter : JsonConverter<GitRef>
{
    public override GitRef Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "type") switch
        {
            "Branch" => new GitRef.Branch(Json.Deserialize<GitRefBranchVariant>(root, options)),
            "Tag" => new GitRef.TagVariant(Json.Deserialize<GitRefTagVariant>(root, options)),
            var tag => new GitRef.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, GitRef value, JsonSerializerOptions options)
    {
        if (value is GitRef.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case GitRef.Branch variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case GitRef.TagVariant variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "type", value.Type, fields, options);
    }
}
