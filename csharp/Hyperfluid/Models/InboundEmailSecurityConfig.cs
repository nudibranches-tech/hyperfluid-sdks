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
/// Security policy applied to every email, regardless of transport.
/// Verdicts from SPF/DKIM/DMARC are always surfaced in attachment metadata so downstream
/// consumers can apply their own policy on top of whatever the pipeline enforces.
/// </summary>
public sealed partial record InboundEmailSecurityConfig
{
    /// <summary>
    /// If set, only these MIME content-types are accepted.
    /// Takes precedence over <c>blocked_content_types</c>.
    /// </summary>
    [JsonPropertyName("allowed_content_types")]
    public IReadOnlyList<string>? AllowedContentTypes { get; init; }

    /// <summary>The <c>antivirus</c> property.</summary>
    [JsonPropertyName("antivirus")]
    public AntivirusConfig? Antivirus { get; init; }

    /// <summary>The <c>auth_policy</c> property.</summary>
    [JsonPropertyName("auth_policy")]
    public EmailAuthPolicy? AuthPolicy { get; init; }

    /// <summary>
    /// MIME content-types that are always rejected (e.g. <c>["application/x-msdownload"]</c>).
    /// Matched as a prefix so <c>"application/x-"</c> blocks all <c>application/x-*</c> types.
    /// </summary>
    [JsonPropertyName("blocked_content_types")]
    public IReadOnlyList<string>? BlockedContentTypes { get; init; }

    /// <summary>
    /// Maximum size in bytes for a single attachment. <c>null</c> = unlimited.
    /// </summary>
    [JsonPropertyName("max_attachment_bytes")]
    public long? MaxAttachmentBytes { get; init; }

    /// <summary>
    /// Maximum total raw email size in bytes. <c>null</c> = unlimited.
    /// </summary>
    [JsonPropertyName("max_email_bytes")]
    public long? MaxEmailBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InboundEmailSecurityConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowedContentTypes, other.AllowedContentTypes)
        && global::Hyperfluid.Equality.Equal(Antivirus, other.Antivirus)
        && global::Hyperfluid.Equality.Equal(AuthPolicy, other.AuthPolicy)
        && global::Hyperfluid.Equality.Equal(BlockedContentTypes, other.BlockedContentTypes)
        && global::Hyperfluid.Equality.Equal(MaxAttachmentBytes, other.MaxAttachmentBytes)
        && global::Hyperfluid.Equality.Equal(MaxEmailBytes, other.MaxEmailBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedContentTypes));
        hash.Add(global::Hyperfluid.Equality.Hash(Antivirus));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(BlockedContentTypes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxAttachmentBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxEmailBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
