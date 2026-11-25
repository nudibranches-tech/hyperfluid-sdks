// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Delivery kinds, all delivered end to end. The webhook kinds share one
/// transport (an HTTPS POST to a capability URL) and differ only in payload
/// shape, so they differ here only by the hosts their URL must be on.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ChannelKind>))]
public readonly partial record struct ChannelKind(string Value) : IStringEnum<ChannelKind>
{
    /// <summary><c>email</c></summary>
    public static ChannelKind Email { get; } = new("email");

    /// <summary><c>slack_webhook</c></summary>
    public static ChannelKind SlackWebhook { get; } = new("slack_webhook");

    /// <summary><c>discord_webhook</c></summary>
    public static ChannelKind DiscordWebhook { get; } = new("discord_webhook");

    /// <summary><c>teams_webhook</c></summary>
    public static ChannelKind TeamsWebhook { get; } = new("teams_webhook");

    /// <summary><c>matrix</c></summary>
    public static ChannelKind Matrix { get; } = new("matrix");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "email" or "slack_webhook" or "discord_webhook" or "teams_webhook" or "matrix";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>email</c></summary>
        public const string Email = "email";

        /// <summary><c>slack_webhook</c></summary>
        public const string SlackWebhook = "slack_webhook";

        /// <summary><c>discord_webhook</c></summary>
        public const string DiscordWebhook = "discord_webhook";

        /// <summary><c>teams_webhook</c></summary>
        public const string TeamsWebhook = "teams_webhook";

        /// <summary><c>matrix</c></summary>
        public const string Matrix = "matrix";
    }

    static ChannelKind IStringEnum<ChannelKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ChannelKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
