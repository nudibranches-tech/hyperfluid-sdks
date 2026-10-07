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
/// Managed agent-mail availability (ADR-0027 / PRD-006). Contract with the
/// console wizard — keep this exact shape: <c>enabled</c> is always present,
/// <c>domain</c> is the platform mail domain (e.g. <c>"agents.acme-cloud.eu"</c>) and
/// <c>null</c> when managed mail is disabled.
/// </summary>
public sealed partial record ManagedMailConfigResponse
{
    /// <summary>
    /// Domain managed mailboxes are provisioned under. <c>null</c> iff <c>enabled</c>
    /// is false.
    /// </summary>
    [JsonPropertyName("domain")]
    public string? Domain { get; init; }

    /// <summary>
    /// True when the platform is configured for managed mailboxes
    /// (<c>HF_MAIL_DOMAIN</c> set on the console).
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedMailConfigResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Domain, other.Domain)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Domain));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
