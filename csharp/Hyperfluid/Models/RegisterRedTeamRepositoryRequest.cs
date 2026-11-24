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
/// <c>POST /repositories</c>: register a repository with its tracked branch.
/// </summary>
public sealed partial record RegisterRedTeamRepositoryRequest
{
    /// <summary>
    /// The registrant attests the organization is authorised to audit this
    /// repository. Must be <c>true</c>; recorded in the audit log.
    /// </summary>
    [JsonPropertyName("attestation")]
    public required bool Attestation { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required RedTeamScmProvider Provider { get; init; }

    /// <summary>
    /// An organization-scoped <c>scm_credential</c> secret that reads the
    /// repository. Required unless the <c>red_team_public_repositories</c> rule
    /// allows an anonymous clone; always required on the in-cluster forge.
    /// </summary>
    [JsonPropertyName("scm_secret_id")]
    public Guid? ScmSecretId { get; init; }

    /// <summary>
    /// The branch whose runs build the environment's findings (D9).
    /// </summary>
    [JsonPropertyName("tracked_ref")]
    public required string TrackedRef { get; init; }

    /// <summary>
    /// The clone URL: <c>https://…</c> with no userinfo, query or fragment
    /// (<c>http://</c> only for the in-cluster forge).
    /// </summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegisterRedTeamRepositoryRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attestation, other.Attestation)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(ScmSecretId, other.ScmSecretId)
        && global::Hyperfluid.Equality.Equal(TrackedRef, other.TrackedRef)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attestation));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(TrackedRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
