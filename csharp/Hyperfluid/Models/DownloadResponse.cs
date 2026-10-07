// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DownloadResponse</c> object.</summary>
public sealed partial record DownloadResponse
{
    /// <summary>The <c>arch</c> property.</summary>
    [JsonPropertyName("arch")]
    public required string Arch { get; init; }

    /// <summary>
    /// Root-relative; Terraform resolves it against the registry host it queried.
    /// </summary>
    [JsonPropertyName("download_url")]
    public required string DownloadUrl { get; init; }

    /// <summary>The <c>filename</c> property.</summary>
    [JsonPropertyName("filename")]
    public required string Filename { get; init; }

    /// <summary>The <c>os</c> property.</summary>
    [JsonPropertyName("os")]
    public required string Os { get; init; }

    /// <summary>The <c>protocols</c> property.</summary>
    [JsonPropertyName("protocols")]
    public required IReadOnlyList<string> Protocols { get; init; }

    /// <summary>The <c>shasum</c> property.</summary>
    [JsonPropertyName("shasum")]
    public required string Shasum { get; init; }

    /// <summary>The <c>shasums_signature_url</c> property.</summary>
    [JsonPropertyName("shasums_signature_url")]
    public required string ShasumsSignatureUrl { get; init; }

    /// <summary>The <c>shasums_url</c> property.</summary>
    [JsonPropertyName("shasums_url")]
    public required string ShasumsUrl { get; init; }

    /// <summary>The <c>signing_keys</c> property.</summary>
    [JsonPropertyName("signing_keys")]
    public required SigningKeys SigningKeys { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DownloadResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Arch, other.Arch)
        && global::Hyperfluid.Equality.Equal(DownloadUrl, other.DownloadUrl)
        && global::Hyperfluid.Equality.Equal(Filename, other.Filename)
        && global::Hyperfluid.Equality.Equal(Os, other.Os)
        && global::Hyperfluid.Equality.Equal(Protocols, other.Protocols)
        && global::Hyperfluid.Equality.Equal(Shasum, other.Shasum)
        && global::Hyperfluid.Equality.Equal(ShasumsSignatureUrl, other.ShasumsSignatureUrl)
        && global::Hyperfluid.Equality.Equal(ShasumsUrl, other.ShasumsUrl)
        && global::Hyperfluid.Equality.Equal(SigningKeys, other.SigningKeys)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Arch));
        hash.Add(global::Hyperfluid.Equality.Hash(DownloadUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Filename));
        hash.Add(global::Hyperfluid.Equality.Hash(Os));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocols));
        hash.Add(global::Hyperfluid.Equality.Hash(Shasum));
        hash.Add(global::Hyperfluid.Equality.Hash(ShasumsSignatureUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(ShasumsUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(SigningKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
