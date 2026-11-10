// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The detector that produced a verdict. The wire names are the <c>rule</c> column
/// and what OPA reports in <c>agent_verdicts[&lt;subject&gt;].rule</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VerdictRule>))]
public readonly partial record struct VerdictRule(string Value) : IStringEnum<VerdictRule>
{
    /// <summary><c>looping_agent</c></summary>
    public static VerdictRule LoopingAgent { get; } = new("looping_agent");

    /// <summary><c>catalogue_sweep</c></summary>
    public static VerdictRule CatalogueSweep { get; } = new("catalogue_sweep");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "looping_agent" or "catalogue_sweep";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>looping_agent</c></summary>
        public const string LoopingAgent = "looping_agent";

        /// <summary><c>catalogue_sweep</c></summary>
        public const string CatalogueSweep = "catalogue_sweep";
    }

    static VerdictRule IStringEnum<VerdictRule>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VerdictRule(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
