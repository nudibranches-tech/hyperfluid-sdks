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
/// Mailbox configuration for the <c>mail</c> interface: one account used for both
/// IMAP (inbound) and SMTP (replies).
/// </summary>
/// <remarks>
/// Every field below <c>mode</c> besides <c>display_name</c>/<c>allowed_senders</c> is
/// meaningful, and accepted, **only** in <c>External</c> mode (FR6): a <c>Managed</c>
/// payload need not — and, per <c>validate_mail</c>, must not — set them.
/// </remarks>
public sealed partial record AiAgentMailDto
{
    /// <summary>
    /// Senders the agent answers (substring/domain match against the parsed
    /// address). Empty = answer everyone. Both modes.
    /// </summary>
    [JsonPropertyName("allowed_senders")]
    public IReadOnlyList<string>? AllowedSenders { get; init; }

    /// <summary>
    /// Friendly name recipients see instead of the bare address
    /// (<c>Support Assistant &lt;agent@example.com&gt;</c>), so several agents sharing a
    /// domain stay distinguishable. Omit to fall back to the agent's name. Printable
    /// single-line text, at most 64 characters. Both modes.
    /// </summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// From address on replies (usually the mailbox address). External mode
    /// only.
    /// </summary>
    [JsonPropertyName("from_address")]
    public string? FromAddress { get; init; }

    /// <summary>
    /// IMAP server host (e.g. <c>ssl0.ovh.net</c>). External mode only.
    /// </summary>
    [JsonPropertyName("imap_host")]
    public string? ImapHost { get; init; }

    /// <summary>
    /// IMAP port (993 for implicit TLS). External mode only.
    /// </summary>
    [JsonPropertyName("imap_port")]
    public int? ImapPort { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public AiAgentMailModeDto? Mode { get; init; }

    /// <summary>
    /// Id of a Passe Partout secret of type <c>plaintext</c> holding the mailbox
    /// password. External mode only.
    /// </summary>
    [JsonPropertyName("password_secret_id")]
    public Guid? PasswordSecretId { get; init; }

    /// <summary>
    /// SMTP server host (e.g. <c>ssl0.ovh.net</c>). External mode only.
    /// </summary>
    [JsonPropertyName("smtp_host")]
    public string? SmtpHost { get; init; }

    /// <summary>
    /// SMTP port (465 implicit TLS, 587 STARTTLS). External mode only.
    /// </summary>
    [JsonPropertyName("smtp_port")]
    public int? SmtpPort { get; init; }

    /// <summary>
    /// TLS on the mail connections; defaults to <c>true</c> when omitted. Disable
    /// only for in-cluster dev servers. External mode only — a managed payload
    /// must leave it unset (managed mode is always in-cluster plaintext), and
    /// an explicit value is rejected there like every other external-only
    /// field rather than silently overridden.
    /// </summary>
    [JsonPropertyName("use_tls")]
    public bool? UseTls { get; init; }

    /// <summary>
    /// Login for both IMAP and SMTP (usually the mailbox address). External
    /// mode only.
    /// </summary>
    [JsonPropertyName("username")]
    public string? Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentMailDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowedSenders, other.AllowedSenders)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(FromAddress, other.FromAddress)
        && global::Hyperfluid.Equality.Equal(ImapHost, other.ImapHost)
        && global::Hyperfluid.Equality.Equal(ImapPort, other.ImapPort)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(PasswordSecretId, other.PasswordSecretId)
        && global::Hyperfluid.Equality.Equal(SmtpHost, other.SmtpHost)
        && global::Hyperfluid.Equality.Equal(SmtpPort, other.SmtpPort)
        && global::Hyperfluid.Equality.Equal(UseTls, other.UseTls)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedSenders));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(FromAddress));
        hash.Add(global::Hyperfluid.Equality.Hash(ImapHost));
        hash.Add(global::Hyperfluid.Equality.Hash(ImapPort));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(SmtpHost));
        hash.Add(global::Hyperfluid.Equality.Hash(SmtpPort));
        hash.Add(global::Hyperfluid.Equality.Hash(UseTls));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
