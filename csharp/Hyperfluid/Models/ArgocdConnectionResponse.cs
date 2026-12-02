// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdConnectionResponse</c> object.</summary>
public sealed partial record ArgocdConnectionResponse
{
    /// <summary>The <c>argo_version</c> property.</summary>
    [JsonPropertyName("argo_version")]
    public string? ArgoVersion { get; init; }

    /// <summary>
    /// SHA-256 of the CA the connection trusts; the CA itself is never returned.
    /// </summary>
    [JsonPropertyName("ca_sha256")]
    public string? CaSha256 { get; init; }

    /// <summary>The <c>destination_server</c> property.</summary>
    [JsonPropertyName("destination_server")]
    public string? DestinationServer { get; init; }

    /// <summary>The <c>last_check_at</c> property.</summary>
    [JsonPropertyName("last_check_at")]
    public DateTimeOffset? LastCheckAt { get; init; }

    /// <summary>The <c>last_check_error</c> property.</summary>
    [JsonPropertyName("last_check_error")]
    public ArgocdErrorCode? LastCheckError { get; init; }

    /// <summary>The <c>open_records</c> property.</summary>
    [JsonPropertyName("open_records")]
    public required IReadOnlyList<ArgocdOpenRecord> OpenRecords { get; init; }

    /// <summary>The <c>project</c> property.</summary>
    [JsonPropertyName("project")]
    public required string Project { get; init; }

    /// <summary>The <c>project_checked_at</c> property.</summary>
    [JsonPropertyName("project_checked_at")]
    public DateTimeOffset? ProjectCheckedAt { get; init; }

    /// <summary>The <c>project_warnings</c> property.</summary>
    [JsonPropertyName("project_warnings")]
    public required IReadOnlyList<ArgocdProjectWarning> ProjectWarnings { get; init; }

    /// <summary>The <c>token_expires_at</c> property.</summary>
    [JsonPropertyName("token_expires_at")]
    public DateTimeOffset? TokenExpiresAt { get; init; }

    /// <summary>The <c>token_last4</c> property.</summary>
    [JsonPropertyName("token_last4")]
    public required string TokenLast4 { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The <c>version_warning</c> property.</summary>
    [JsonPropertyName("version_warning")]
    public ArgocdVersionWarning? VersionWarning { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdConnectionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ArgoVersion, other.ArgoVersion)
        && global::Hyperfluid.Equality.Equal(CaSha256, other.CaSha256)
        && global::Hyperfluid.Equality.Equal(DestinationServer, other.DestinationServer)
        && global::Hyperfluid.Equality.Equal(LastCheckAt, other.LastCheckAt)
        && global::Hyperfluid.Equality.Equal(LastCheckError, other.LastCheckError)
        && global::Hyperfluid.Equality.Equal(OpenRecords, other.OpenRecords)
        && global::Hyperfluid.Equality.Equal(Project, other.Project)
        && global::Hyperfluid.Equality.Equal(ProjectCheckedAt, other.ProjectCheckedAt)
        && global::Hyperfluid.Equality.Equal(ProjectWarnings, other.ProjectWarnings)
        && global::Hyperfluid.Equality.Equal(TokenExpiresAt, other.TokenExpiresAt)
        && global::Hyperfluid.Equality.Equal(TokenLast4, other.TokenLast4)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(VersionWarning, other.VersionWarning)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ArgoVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(CaSha256));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationServer));
        hash.Add(global::Hyperfluid.Equality.Hash(LastCheckAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastCheckError));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenRecords));
        hash.Add(global::Hyperfluid.Equality.Hash(Project));
        hash.Add(global::Hyperfluid.Equality.Hash(ProjectCheckedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ProjectWarnings));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenLast4));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(VersionWarning));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
