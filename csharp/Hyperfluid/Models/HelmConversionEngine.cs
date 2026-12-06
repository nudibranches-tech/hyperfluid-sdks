// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who converts (plan README, V6). <c>openCode</c> is the opencode v2 runner with
/// an OpenRouter key behind the key proxy. <c>local</c> is reserved: the console
/// and the operator both refuse it (<c>engine_not_available</c>).
/// </summary>
/// <remarks>
/// <c>claudeCode</c> (the Claude Code CLI) is retired with the <c>ws-base/default</c>
/// image (ADR-0074, #6032). It is read and never written: a request naming it
/// is refused, and a CR an earlier release created still parses, so the
/// controller keeps watching it and fails it at its next reconcile. It is in
/// no schema, the CRD's and the API's alike.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionEngine>))]
public readonly partial record struct HelmConversionEngine(string Value) : IStringEnum<HelmConversionEngine>
{
    /// <summary><c>openCode</c></summary>
    public static HelmConversionEngine OpenCode { get; } = new("openCode");

    /// <summary><c>local</c></summary>
    public static HelmConversionEngine Local { get; } = new("local");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "openCode" or "local";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>openCode</c></summary>
        public const string OpenCode = "openCode";

        /// <summary><c>local</c></summary>
        public const string Local = "local";
    }

    static HelmConversionEngine IStringEnum<HelmConversionEngine>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionEngine(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
