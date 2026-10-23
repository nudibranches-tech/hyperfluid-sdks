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
/// Credential payload for a new <c>GithubConnection</c>. Stored as an org-scoped
/// user-secret in the platform secret store; never returned by any read
/// endpoint.
/// </summary>
/// <remarks>
/// <para>
/// Deliberately **not** <c>Serialize</c> (nothing serializes an inbound credential —
/// the stored document is built from the domain type) and its [<c>fmt::Debug</c>] is
/// hand-written to redact the secret material: a derived <c>Debug</c> puts the raw
/// PAT or App private key one <c>{:?}</c> — an axum rejection log, a <c>dbg!</c>, a
/// <c>tracing</c> field — away from the log pipeline.
/// </para>
/// Match on the nested variant records. <see cref="Unrecognized"/> holds variants added to the API
/// after this SDK version, as raw JSON.
/// </remarks>
[JsonConverter(typeof(GithubConnectionCredentialDtoConverter))]
public abstract partial record GithubConnectionCredentialDto
{
    private GithubConnectionCredentialDto() { }

    /// <summary>The <c>kind</c> tag of this variant.</summary>
    public abstract string Kind { get; }

    /// <summary>The <c>pat</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record Pat(GithubConnectionCredentialDtoPatVariant Value) : GithubConnectionCredentialDto
    {
        /// <inheritdoc/>
        public override string Kind => "pat";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="Pat"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator GithubConnectionCredentialDto(GithubConnectionCredentialDtoPatVariant value) =>
        new Pat(value);

    /// <summary>The <c>github_app</c> variant.</summary>
    /// <param name="Value">The fields of the variant.</param>
    public sealed record GithubApp(GithubConnectionCredentialDtoGithubAppVariant Value) : GithubConnectionCredentialDto
    {
        /// <inheritdoc/>
        public override string Kind => "github_app";
    }

    /// <summary>Wraps <paramref name="value"/> in <see cref="GithubApp"/>.</summary>
    /// <param name="value">The fields of the variant.</param>
    public static implicit operator GithubConnectionCredentialDto(
        GithubConnectionCredentialDtoGithubAppVariant value
    ) => new GithubApp(value);

    /// <summary>A variant unknown to this SDK version, kept as the raw JSON object.</summary>
    /// <param name="Tag">The <c>kind</c> of the variant.</param>
    /// <param name="Raw">The whole JSON object.</param>
    public sealed record Unrecognized(string Tag, JsonElement Raw) : GithubConnectionCredentialDto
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

internal sealed class GithubConnectionCredentialDtoConverter : JsonConverter<GithubConnectionCredentialDto>
{
    public override GithubConnectionCredentialDto Read(
        ref Utf8JsonReader reader,
        Type typeToConvert,
        JsonSerializerOptions options
    )
    {
        using var document = JsonDocument.ParseValue(ref reader);
        var root = document.RootElement;
        return Json.Tag(root, "kind") switch
        {
            "pat" => new GithubConnectionCredentialDto.Pat(
                Json.Deserialize<GithubConnectionCredentialDtoPatVariant>(root, options)
            ),
            "github_app" => new GithubConnectionCredentialDto.GithubApp(
                Json.Deserialize<GithubConnectionCredentialDtoGithubAppVariant>(root, options)
            ),
            var tag => new GithubConnectionCredentialDto.Unrecognized(tag ?? string.Empty, root.Clone()),
        };
    }

    public override void Write(
        Utf8JsonWriter writer,
        GithubConnectionCredentialDto value,
        JsonSerializerOptions options
    )
    {
        if (value is GithubConnectionCredentialDto.Unrecognized unrecognized)
        {
            unrecognized.Raw.WriteTo(writer);
            return;
        }
        var fields = new List<KeyValuePair<string, JsonNode?>>();
        switch (value)
        {
            case GithubConnectionCredentialDto.Pat variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
            case GithubConnectionCredentialDto.GithubApp variant:
                fields.AddRange(Json.ToObject(variant.Value, options));
                break;
        }
        Json.WriteTagged(writer, "kind", value.Kind, fields, options);
    }
}
