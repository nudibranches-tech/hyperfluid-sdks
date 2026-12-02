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
/// <c>POST /repositories</c>.
/// </summary>
public sealed partial record RegisterHelmConversionRepositoryRequest
{
    /// <summary>
    /// The registrant attests the organization may convert this repository.
    /// Must be <c>true</c>; recorded in the audit log.
    /// </summary>
    [JsonPropertyName("attestation")]
    public required bool Attestation { get; init; }

    /// <summary>
    /// An organization-scoped <c>scm_credential</c> secret that reads the
    /// repository.
    /// </summary>
    [JsonPropertyName("clone_secret_id")]
    public required Guid CloneSecretId { get; init; }

    /// <summary>
    /// The branch a conversion starts from and a pull request targets. A
    /// branch name, never a commit.
    /// </summary>
    [JsonPropertyName("default_ref")]
    public required string DefaultRef { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required RedTeamScmProvider Provider { get; init; }

    /// <summary>
    /// The clone URL: <c>https://...</c> with no userinfo, query or fragment
    /// (<c>http://</c> only for the in-cluster forge).
    /// </summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>
    /// An organization-scoped <c>scm_credential</c> secret that may push one branch
    /// and open a pull request. It is bound to this repository's URL, must
    /// reach this repository only, and is never used until the repository's
    /// pull-request consent is given.
    /// </summary>
    [JsonPropertyName("write_secret_id")]
    public Guid? WriteSecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegisterHelmConversionRepositoryRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attestation, other.Attestation)
        && global::Hyperfluid.Equality.Equal(CloneSecretId, other.CloneSecretId)
        && global::Hyperfluid.Equality.Equal(DefaultRef, other.DefaultRef)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(WriteSecretId, other.WriteSecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attestation));
        hash.Add(global::Hyperfluid.Equality.Hash(CloneSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
