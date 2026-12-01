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
/// The preview of a finding's hand-off to a new Code session: what the member
/// reads before starting it with <c>POST …/code/sessions</c> and
/// <c>handoff: {run_id, finding_id}</c>, which resolves the same fields server
/// side into a <c>security_review</c> session. Its prompt reaches the agent only if
/// the agent asks before every write-class tool call.
/// </summary>
public sealed partial record RedTeamCodeHandoffResponse
{
    /// <summary>The <c>finding_id</c> property.</summary>
    [JsonPropertyName("finding_id")]
    public required Guid FindingId { get; init; }

    /// <summary>
    /// Markdown, the audit's strings fenced as in the workstation hand-off.
    /// </summary>
    [JsonPropertyName("prompt")]
    public required string Prompt { get; init; }

    /// <summary>
    /// <c>github</c>, <c>gitlab</c> or <c>forgejo</c>.
    /// </summary>
    [JsonPropertyName("repository_provider")]
    public required string RepositoryProvider { get; init; }

    /// <summary>The <c>repository_url</c> property.</summary>
    [JsonPropertyName("repository_url")]
    public required string RepositoryUrl { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>
    /// The repository's organization credential, when it has one.
    /// </summary>
    [JsonPropertyName("scm_secret_id")]
    public Guid? ScmSecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamCodeHandoffResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FindingId, other.FindingId)
        && global::Hyperfluid.Equality.Equal(Prompt, other.Prompt)
        && global::Hyperfluid.Equality.Equal(RepositoryProvider, other.RepositoryProvider)
        && global::Hyperfluid.Equality.Equal(RepositoryUrl, other.RepositoryUrl)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(ScmSecretId, other.ScmSecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FindingId));
        hash.Add(global::Hyperfluid.Equality.Hash(Prompt));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryProvider));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
