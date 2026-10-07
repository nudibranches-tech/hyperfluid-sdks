// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>Finding</c> object.</summary>
public sealed partial record Finding
{
    /// <summary>The <c>fixed_version</c> property.</summary>
    [JsonPropertyName("fixed_version")]
    public string? FixedVersion { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>installed_version</c> property.</summary>
    [JsonPropertyName("installed_version")]
    public required string InstalledVersion { get; init; }

    /// <summary>The <c>pkg_name</c> property.</summary>
    [JsonPropertyName("pkg_name")]
    public required string PkgName { get; init; }

    /// <summary>The <c>primary_url</c> property.</summary>
    [JsonPropertyName("primary_url")]
    public string? PrimaryUrl { get; init; }

    /// <summary>The <c>severity</c> property.</summary>
    [JsonPropertyName("severity")]
    public required string Severity { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public required string Target { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public string? Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Finding? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FixedVersion, other.FixedVersion)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InstalledVersion, other.InstalledVersion)
        && global::Hyperfluid.Equality.Equal(PkgName, other.PkgName)
        && global::Hyperfluid.Equality.Equal(PrimaryUrl, other.PrimaryUrl)
        && global::Hyperfluid.Equality.Equal(Severity, other.Severity)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FixedVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InstalledVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(PkgName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Severity));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
