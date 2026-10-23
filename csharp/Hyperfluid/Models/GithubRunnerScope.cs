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
/// Where the runner scale set registers on GitHub.
/// </summary>
/// <remarks>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(GithubRunnerScopeConverter))]
public abstract partial record GithubRunnerScope
{
    private GithubRunnerScope() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>org</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Org(GithubRunnerScopeOrgVariant Value) : GithubRunnerScope
    {
        /// <inheritdoc/>
        public override string Kind => "org";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Org"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator GithubRunnerScope(GithubRunnerScopeOrgVariant value) => new Org(value);

    /// <summary>The <c>repo</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Repo(GithubRunnerScopeRepoVariant Value) : GithubRunnerScope
    {
        /// <inheritdoc/>
        public override string Kind => "repo";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Repo"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator GithubRunnerScope(GithubRunnerScopeRepoVariant value) => new Repo(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : GithubRunnerScope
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

internal sealed class GithubRunnerScopeConverter : JsonConverter<GithubRunnerScope>
{
    public override GithubRunnerScope Read(ref Utf8JsonReader reader, Type typeToConvert, JsonSerializerOptions options)
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "org" => new GithubRunnerScope.Org(Json.Deserialize<GithubRunnerScopeOrgVariant>(root, options)),
            "repo" => new GithubRunnerScope.Repo(Json.Deserialize<GithubRunnerScopeRepoVariant>(root, options)),
            var tag => new GithubRunnerScope.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(Utf8JsonWriter writer, GithubRunnerScope value, JsonSerializerOptions options)
    {
        if (value is GithubRunnerScope.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case GithubRunnerScope.Org variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case GithubRunnerScope.Repo variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
